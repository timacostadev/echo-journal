package com.acostim.echojournal.features.home.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.JournalMediaPlayer
import com.acostim.echojournal.core.domain.JournalMediaRecorder
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.RecordingTimer
import com.acostim.echojournal.core.useCase.CreateAmplitudesFile
import com.acostim.echojournal.core.useCase.CreateFile
import com.acostim.echojournal.features.create.presentation.viewmodel.Entry
import com.acostim.echojournal.features.home.domain.JournalHeader
import com.acostim.echojournal.features.home.domain.JournalListEntry
import com.acostim.echojournal.features.home.domain.PlayableJournalEntry
import com.acostim.echojournal.features.home.domain.SelectableMood
import com.acostim.echojournal.features.home.domain.SelectableTopic
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

class HomeViewModel(
    private val recordingTimer: RecordingTimer,
    private val journalMediaPlayer: JournalMediaPlayer,
    private val journalMediaRecorder: JournalMediaRecorder,
    private val repository: JournalRepository,
    private val createAmplitudesFile: CreateAmplitudesFile,
    private val createFile: CreateFile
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

    private var currentlyPlayingId: Int? = null
    private var recordingFilePath: String? = null
    private var isPlaying: Boolean = false
    private var audioAmplitudes = emptyList<Float>()

    init {
        observeEntryRecordingTime()
        observeRecordings()
        observeTopics()
    }

    private fun observeEntryRecordingTime() {
        recordingTimer.millis
            .onEach { time -> _uiState.update { it.copy(recordingTime = time) } }
            .launchIn(viewModelScope)
    }

    private fun observeRecordings() {
        repository.journalEntries.onEach { recordings ->
            _uiState.update {
                it.copy(
                    recordings = recordings
                        .map { recording -> PlayableJournalEntry(recording) }
                        .groupBy { it.entry.date.date }
                        .toSortedMap(compareByDescending { it })
                        .flatMap { (date, recordings) ->
                            listOf(date.toTimeHeader()) + recordings
                        }
                )
            }
        }.launchIn(viewModelScope)
    }

    private fun LocalDate.toTimeHeader(): JournalHeader {
        val now: LocalDate = Clock.System.now().toLocalDateTime(TimeZone.UTC).date

        return when {
            this == now -> JournalHeader.Today
            this.dayOfYear == now.dayOfYear - 1 -> JournalHeader.Yesterday
            else -> JournalHeader.OnDate(this)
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
            HomeAction.OnRequestAudioPermission -> requestRecordAudioPermission()
            HomeAction.OnToggleAllMoodsFilter -> toggleAllMoodsFilter()
            is HomeAction.OnSelectMood -> selectMood(action.mood)
            HomeAction.OnToggleAllTopicsFilter -> toggleAllTopicsFilter()
            is HomeAction.OnSelectTopic -> selectTopic(action.topic)
            is HomeAction.OnPlayEntry -> play(action.entry)
            is HomeAction.OnPauseEntry -> pause(action.entry)
            HomeAction.OnStartRecording -> startRecording()
            HomeAction.OnPauseRecording -> pauseRecording()
            HomeAction.OnResumeRecording -> resumeRecording()
            HomeAction.OnStopRecording -> stopRecordingAndNavigate()
            HomeAction.OnCancelRecording -> cancelRecording()
            is HomeAction.OnToggleBottomSheet -> toggleBottomSheet(action.isShown)
        }
    }

    private fun cancelRecording() {
        journalMediaRecorder.stop()
        recordingTimer.reset()
        _uiState.update {
            it.copy(
                recordingState = RecordingState.Idle,
                onToggleBottomSheet = false
            )
        }
    }

    private fun requestRecordAudioPermission() {
        viewModelScope.launch {
            _events.send(HomeEvent.RequestRecordAudioPermission)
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

        repository.journalEntries.onEach { recordings ->
            _uiState.update {
                it.copy(
                    recordings =
                        recordings.filter { it.matchesFilters(selectedMoods, selectedTopics) }
                            .map { recording -> PlayableJournalEntry(recording) }
                            .groupBy { it.entry.date.date }
                            .toSortedMap(compareByDescending { it })
                            .flatMap { (date, recordings) ->
                                listOf(date.toTimeHeader()) + recordings
                            }
                )
            }
        }.launchIn(viewModelScope)
    }

    private fun Entry.matchesFilters(
        selectedMoods: List<MoodType>,
        selectedTopics: List<String>
    ): Boolean {
        return (selectedMoods.isEmpty() || mood?.type in selectedMoods) && (selectedTopics.isEmpty() || topics.any { it.name in selectedTopics })
    }

    private fun play(playableRecording: PlayableJournalEntry) {
        viewModelScope.launch {
            if (currentlyPlayingId != null && currentlyPlayingId != playableRecording.entry.id) {
                journalMediaPlayer.reset()
                stopPlayback()
            }

            isPlaying = true

            val isSameRecording = currentlyPlayingId == playableRecording.entry.id

            if (isSameRecording) {
                journalMediaPlayer.play(playableRecording.entry.filePath) {
                    stopPlayback()
                }
            } else {
                stopPlayback()
                currentlyPlayingId = playableRecording.entry.id
                journalMediaPlayer.play(playableRecording.entry.filePath) {
                    stopPlayback()
                }
            }
            updatePlaybackState(playableRecording)
        }
    }

    private fun pause(playableRecording: PlayableJournalEntry) {
        viewModelScope.launch {
            journalMediaPlayer.pause()
            isPlaying = false
            updatePlaybackState(playableRecording)
        }
    }

    private suspend fun updatePlaybackState(playableRecording: PlayableJournalEntry) {
        journalMediaPlayer.elapsedTimeFlow.collect { duration ->
            _uiState.update { state ->
                state.copy(
                    recordings = state.recordings.map { entry ->
                        when (entry) {
                            is PlayableJournalEntry -> {
                                if (entry.entry.id == playableRecording.entry.id) {
                                    entry.copy(
                                        entry = entry.entry.copy(
                                            isPlaying = isPlaying,
                                            elapsedTime = duration
                                        )

                                    )
                                } else {
                                    entry.copy(
                                        entry = entry.entry.copy(
                                            isPlaying = false,
                                            elapsedTime = 0L
                                        )

                                    )
                                }
                            }

                            is JournalHeader -> entry
                        }
                    }
                )
            }
        }
    }

    private fun stopPlayback() {
        _uiState.update { state ->
            state.copy(
                recordings = state.recordings.map { entry ->
                    when (entry) {
                        is PlayableJournalEntry -> entry.copy(
                            entry = entry.entry.copy(
                                isPlaying = false,
                                elapsedTime = 0L
                            )
                        )

                        is JournalHeader -> entry
                    }
                }
            )
        }
    }


    private fun startRecording() {
        recordingFilePath = createFile()
        recordingFilePath?.let { recordingFilePath ->
            journalMediaRecorder.init(recordingFilePath)
            recordingTimer.start()
            _uiState.update { it.copy(recordingState = RecordingState.Recording) }
        }

        viewModelScope.launch {
            journalMediaRecorder.start().collect {
                audioAmplitudes = audioAmplitudes.toMutableList().apply { add(it) }
            }
        }
    }

    private fun pauseRecording() {
        viewModelScope.launch {
            journalMediaRecorder.pause()
            recordingTimer.pause()
            _uiState.update { it.copy(recordingState = RecordingState.Paused) }
        }
    }

    private fun resumeRecording() {
        viewModelScope.launch {
            journalMediaRecorder.resume()
            recordingTimer.start()
            _uiState.update { it.copy(recordingState = RecordingState.Recording) }
        }
    }

    private fun stopRecordingAndNavigate() {
        viewModelScope.launch {
            createAmplitudesFile(audioAmplitudes)
            _uiState.update {
                it.copy(
                    recordingState = RecordingState.Idle,
                    onToggleBottomSheet = false,
                    recordingTime = 0L
                )
            }

            journalMediaRecorder.stop()
            recordingTimer.reset()

            recordingFilePath?.let { recordingFilePath ->
                _events.send(HomeEvent.OnNavigateToCreateMood(draftId = recordingFilePath))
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
    val recordings: List<JournalListEntry> = emptyList(),
    val onToggleBottomSheet: Boolean = false,
    val recordingState: RecordingState = RecordingState.Idle,
    val recordingTime: Long = 0L,
)

sealed interface HomeEvent {
    data object RequestRecordAudioPermission : HomeEvent
    data class OnNavigateToCreateMood(val draftId: String) : HomeEvent
}

sealed interface HomeAction {
    data object OnRequestAudioPermission : HomeAction
    data class OnToggleBottomSheet(val isShown: Boolean) : HomeAction
    data object OnToggleAllMoodsFilter : HomeAction
    data class OnSelectMood(val mood: SelectableMood) : HomeAction
    data object OnToggleAllTopicsFilter : HomeAction
    data class OnSelectTopic(val topic: SelectableTopic) : HomeAction
    data class OnPlayEntry(val entry: PlayableJournalEntry) : HomeAction
    data class OnPauseEntry(val entry: PlayableJournalEntry) : HomeAction
    data object OnStartRecording : HomeAction
    data object OnPauseRecording : HomeAction
    data object OnResumeRecording : HomeAction
    data object OnStopRecording : HomeAction
    data object OnCancelRecording : HomeAction
}
