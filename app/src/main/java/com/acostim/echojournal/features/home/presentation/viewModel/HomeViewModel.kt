package com.acostim.echojournal.features.home.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.JournalMediaPlayer
import com.acostim.echojournal.core.domain.JournalMediaRecorder
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import com.acostim.echojournal.features.home.domain.MoodRecordingHeader
import com.acostim.echojournal.features.home.domain.MoodRecordingListEntry
import com.acostim.echojournal.features.home.domain.PlayableMoodRecording
import com.acostim.echojournal.features.home.domain.SelectableMood
import com.acostim.echojournal.features.home.domain.SelectableTopic
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

class HomeViewModel(
    private val journalMediaPlayer: JournalMediaPlayer,
    private val journalMediaRecorder: JournalMediaRecorder,
    private val repository: JournalRepository,
) : ViewModel() {
    private val moods = listOf(
        SelectableMood(MoodType.EXCITED, R.drawable.mood_excited_active_on, R.string.excited),
        SelectableMood(MoodType.PEACEFUL, R.drawable.mood_peaceful_active_on, R.string.peaceful),
        SelectableMood(MoodType.NEUTRAL, R.drawable.mood_neutral_active_on, R.string.neutral),
        SelectableMood(MoodType.SAD, R.drawable.mood_sad_active_on, R.string.sad),
        SelectableMood(MoodType.STRESSED, R.drawable.mood_stressed_active_on, R.string.stressed)
    )

    private val _uiState = MutableStateFlow(HomeUiState(moods = moods))
    val uiState: StateFlow<HomeUiState> = _uiState

    private val _events: Channel<HomeEvent> = Channel()
    val events = _events.receiveAsFlow()

    private var newRecordingPath: String? = null

    private var currentlyPlayingId: String? = null
    private var isPlaying: Boolean = false

    init {
        observeRecordingDuration()
        observeRecordings()
        observeTopics()
    }

    private fun observeRecordingDuration() {
        journalMediaRecorder.elapsedTimeFlow
            .onEach { duration -> _uiState.update { it.copy(recordingDuration = duration) } }
            .launchIn(viewModelScope)
    }

    private fun observeRecordings() {
        repository.moodRecordings.onEach { recordings ->
            _uiState.update {
                it.copy(recordings = recordings
                    .map { recording -> PlayableMoodRecording(recording) }
                    .groupBy { it.recording.createdAt.date }
                    .toSortedMap(compareByDescending { it })
                    .flatMap { (date, recordings) ->
                        listOf(date.toTimeHeader()) + recordings
                    }
                )
            }
        }.launchIn(viewModelScope)
    }

    private fun LocalDate.toTimeHeader(): MoodRecordingHeader {
        val now: LocalDate = Clock.System.now().toLocalDateTime(TimeZone.UTC).date

        return when {
            this == now -> MoodRecordingHeader.Today
            this.dayOfYear == now.dayOfYear - 1 -> MoodRecordingHeader.Yesterday
            else -> MoodRecordingHeader.OnDate(this)
        }
    }

    private fun observeTopics() {
        repository.topics.onEach { topics ->
            _uiState.update {
                it.copy(topics = topics.map { SelectableTopic(it, false) })
            }
        }.launchIn(viewModelScope)
    }

    fun onAction(action: HomeAction) {
        when (action) {
            HomeAction.OnToggleAllMoodsFilter -> toggleAllMoodsFilter()
            is HomeAction.OnSelectMood -> selectMood(action.mood)
            HomeAction.OnToggleAllTopicsFilter -> toggleAllTopicsFilter()
            is HomeAction.OnSelectTopic -> selectTopic(action.topic)
            is HomeAction.OnPlayRecording -> togglePlayPauseRecording(action.recording)
            HomeAction.OnStartRecording -> startRecording()
            HomeAction.OnPauseRecording -> pauseRecording()
            HomeAction.OnResumeRecording -> resumeRecording()
            HomeAction.OnStopRecording -> stopRecordingAndNavigate()
            is HomeAction.OnToggleBottomSheet -> toggleBottomSheet(action.isShown)
        }
    }

    private fun toggleAllMoodsFilter() {
        _uiState.update {
            it.copy(
                isAllMoodsFilterOpen = !it.isAllMoodsFilterOpen,
                isAllTopicsFilterOpen = false
            )
        }
    }

    private fun toggleAllTopicsFilter() {
        _uiState.update {
            it.copy(
                isAllTopicsFilterOpen = !it.isAllTopicsFilterOpen,
                isAllMoodsFilterOpen = false
            )
        }
    }

    private fun selectMood(mood: SelectableMood) {
        _uiState.update {
            it.copy(moods = it.moods.map { selectableMood ->
                selectableMood.copy(isSelected = selectableMood.moodType == mood.moodType != selectableMood.isSelected)
            })
        }
        filterRecordings()
    }

    private fun selectTopic(topic: SelectableTopic) {
        _uiState.update {
            it.copy(topics = it.topics.map { selectableTopic ->
                selectableTopic.copy(isSelected = selectableTopic.topic == topic.topic != selectableTopic.isSelected)
            })
        }
        filterRecordings()
    }


    private fun filterRecordings() {
        val selectedMoods = _uiState.value.moods.filter { it.isSelected }.map { it.moodType }
        val selectedTopics = _uiState.value.topics.filter { it.isSelected }.map { it.topic.name }

        repository.moodRecordings.onEach { recordings ->
            _uiState.update {
                it.copy(recordings =
                recordings.filter { it.matchesFilters(selectedMoods, selectedTopics) }
                    .map { recording -> PlayableMoodRecording(recording) }
                    .groupBy { it.recording.createdAt.date }
                    .toSortedMap(compareByDescending { it })
                    .flatMap { (date, recordings) ->
                        listOf(date.toTimeHeader()) + recordings
                    }
                )
            }
        }.launchIn(viewModelScope)
    }

    private fun MoodRecording.matchesFilters(
        selectedMoods: List<MoodType>,
        selectedTopics: List<String>
    ): Boolean {
        return (selectedMoods.isEmpty() || mood in selectedMoods) && (selectedTopics.isEmpty() || topics.any { it.name in selectedTopics })
    }

    private fun togglePlayPauseRecording(playableRecording: PlayableMoodRecording) {
        val isSameRecording = currentlyPlayingId == playableRecording.recording.id

        viewModelScope.launch {
            if (isSameRecording) {
                isPlaying = !isPlaying
                if (isPlaying) {
                    journalMediaPlayer.play(playableRecording.recording.path) {
                        stopPlayback()
                    }
                } else {
                    journalMediaPlayer.pause()
                }
            } else {
                stopPlayback()
                currentlyPlayingId = playableRecording.recording.id
                isPlaying = true
                journalMediaPlayer.play(playableRecording.recording.path) {
                    stopPlayback()
                }
            }
            updatePlaybackState(playableRecording)
        }
    }

    private suspend fun updatePlaybackState(playableRecording: PlayableMoodRecording) {
        journalMediaPlayer.elapsedTimeFlow.collect { duration ->
            _uiState.update { state ->
                state.copy(
                    recordings = state.recordings.map { entry ->
                        when (entry) {
                            is PlayableMoodRecording -> {
                                if (entry.recording.id == playableRecording.recording.id) {
                                    entry.copy(
                                        isPlaying = isPlaying,
                                        elapsedTime = duration
                                    )
                                } else {
                                    entry.copy(isPlaying = false, elapsedTime = 0L)
                                }
                            }

                            is MoodRecordingHeader -> entry
                        }
                    }
                )
            }
        }
    }

    private fun stopPlayback() {
        isPlaying = false
        _uiState.update { state ->
            state.copy(
                recordings = state.recordings.map { entry ->
                    when (entry) {
                        is PlayableMoodRecording -> entry.copy(
                            elapsedTime = 0L,
                            isPlaying = false
                        )

                        is MoodRecordingHeader -> entry // Preserve headers
                    }
                }
            )
        }
    }


    private fun startRecording() {
        viewModelScope.launch {
            journalMediaRecorder.start()
            _uiState.update { it.copy(recordingState = RecordingState.Recording) }
        }
    }

    private fun pauseRecording() {
        viewModelScope.launch {
            journalMediaRecorder.pause()
            _uiState.update { it.copy(recordingState = RecordingState.Paused) }
        }
    }

    private fun resumeRecording() {
        viewModelScope.launch {
            journalMediaRecorder.resume()
            _uiState.update { it.copy(recordingState = RecordingState.Recording) }
        }
    }

    private fun stopRecordingAndNavigate() {
        viewModelScope.launch {
            newRecordingPath = journalMediaRecorder.stop()
            newRecordingPath?.let { _events.send(HomeEvent.OnNavigateToCreateMood(it)) }
            _uiState.update {
                it.copy(
                    recordingState = RecordingState.Idle,
                    onToggleBottomSheet = false
                )
            }
        }
    }

    private fun toggleBottomSheet(isShown: Boolean) {
        _uiState.update { it.copy(onToggleBottomSheet = isShown) }
    }
}

data class HomeUiState(
    val moods: List<SelectableMood> = emptyList(),
    val isAllMoodsFilterOpen: Boolean = false,
    val topics: List<SelectableTopic> = emptyList(),
    val isAllTopicsFilterOpen: Boolean = false,
    val recordings: List<MoodRecordingListEntry> = emptyList(),
    val onToggleBottomSheet: Boolean = false,
    val recordingState: RecordingState = RecordingState.Idle,
    val recordingDuration: Long = 0L,
)

sealed interface HomeEvent {
    data class OnNavigateToCreateMood(val filePath: String) : HomeEvent
}

sealed interface HomeAction {
    data class OnToggleBottomSheet(val isShown: Boolean) : HomeAction
    data object OnToggleAllMoodsFilter : HomeAction
    data class OnSelectMood(val mood: SelectableMood) : HomeAction
    data object OnToggleAllTopicsFilter : HomeAction
    data class OnSelectTopic(val topic: SelectableTopic) : HomeAction
    data class OnPlayRecording(val recording: PlayableMoodRecording) : HomeAction
    data object OnStartRecording : HomeAction
    data object OnPauseRecording : HomeAction
    data object OnResumeRecording : HomeAction
    data object OnStopRecording : HomeAction
}
