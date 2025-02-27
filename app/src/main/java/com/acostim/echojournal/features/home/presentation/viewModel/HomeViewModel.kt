package com.acostim.echojournal.features.home.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.features.create.presentation.model.PlayableMoodRecording
import com.acostim.echojournal.features.home.data.HomeRepository
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import com.acostim.echojournal.features.home.presentation.model.SelectableMood
import com.acostim.echojournal.features.home.presentation.model.SelectableTopic
import com.acostim.echojournal.features.home.presentation.state.HomeAction
import com.acostim.echojournal.features.home.presentation.state.HomeEvent
import com.acostim.echojournal.features.home.presentation.state.HomeUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: HomeRepository,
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

    init {
        repository.elapsedRecordingTime
            .onEach { duration -> _uiState.update { it.copy(recordingDuration = duration) } }
            .launchIn(viewModelScope)

        viewModelScope.launch {
            repository.getMoodRecordings()
                .map { storedRecordings ->
                    storedRecordings.map { recording ->
                        PlayableMoodRecording(recording = recording)
                    }
                }.collect { recordings ->
                    _uiState.update { it.copy(recordings = recordings) }
                }
        }

        viewModelScope.launch {
            repository.getAllTopics().collect { topics ->
                _uiState.update {
                    it.copy(topics = topics.map { selectableTopic ->
                        SelectableTopic(
                            topic = selectableTopic,
                            isSelected = false
                        )
                    })
                }
            }
            filterRecordings()
        }
    }

    fun onAction(action: HomeAction) {
        when (action) {
            HomeAction.OnToggleAllMoodsFilter -> toggleAllMoodsFilter()
            is HomeAction.OnSelectMood -> selectMood(action.mood)
            HomeAction.OnToggleAllTopicsFilter -> toggleAllTopicsFilter()
            is HomeAction.OnSelectTopic -> selectTopic(action.topic)
            is HomeAction.OnPlayRecording -> {
                playRecording(
                    playableRecording = action.recording,
                    onComplete = {
                        _uiState.update { state ->
                            state.copy(
                                recordings = state.recordings.map { recording ->
                                    recording.copy(elapsedTime = 0L, isPlaying = false)
                                }
                            )
                        }
                    })
            }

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

    private fun selectMood(mood: SelectableMood) {
        _uiState.update {
            it.copy(
                moods = it.moods.map { selectableMood ->
                    if (selectableMood.moodType == mood.moodType) {
                        selectableMood.copy(isSelected = !selectableMood.isSelected)
                    } else {
                        selectableMood
                    }
                })
        }
        filterRecordings()
    }

    private fun toggleAllTopicsFilter() {
        _uiState.update {
            it.copy(
                isAllTopicsFilterOpen = !it.isAllTopicsFilterOpen,
                isAllMoodsFilterOpen = false
            )
        }
    }

    private fun selectTopic(topic: SelectableTopic) {
        _uiState.update {
            it.copy(
                topics = it.topics.map { selectableTopic ->
                    if (selectableTopic.topic == topic.topic) {
                        selectableTopic.copy(isSelected = !selectableTopic.isSelected)
                    } else {
                        selectableTopic
                    }
                })
        }
        filterRecordings()
    }

    private fun filterRecordings() {
        val selectedMoods = _uiState.value.moods.filter { it.isSelected }.map { it.moodType }
        val selectedTopics = _uiState.value.topics.filter { it.isSelected }.map { it.topic.name }

        viewModelScope.launch {
            repository.getMoodRecordings().map { recordings ->
                recordings.filter { recording ->
                    (selectedMoods.isEmpty() || selectedMoods.contains(recording.mood)) && (selectedTopics.isEmpty() || recording.topics.any { it.name in selectedTopics })
                }
            }.map { recording ->
                recording.map { recording ->
                    PlayableMoodRecording(recording = recording)
                }
            }.collect { filteredRecordings ->
                _uiState.update { it.copy(recordings = filteredRecordings) }
            }
        }
    }

    private fun startRecording() {
        viewModelScope.launch {
            repository.startMoodRecording()
            _uiState.update { it.copy(recordingState = RecordingState.Recording) }
        }
    }

    private fun pauseRecording() {
        viewModelScope.launch {
            repository.pauseMoodRecording()
            _uiState.update { it.copy(recordingState = RecordingState.Paused) }
        }
    }

    private fun resumeRecording() {
        viewModelScope.launch {
            repository.resumeMoodRecording()
            _uiState.update { it.copy(recordingState = RecordingState.Recording) }
        }
    }

    private fun stopRecordingAndNavigate() {
        viewModelScope.launch {
            newRecordingPath = repository.stopMoodRecording()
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

    private fun playRecording(playableRecording: PlayableMoodRecording, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            repository.play(playableRecording.recording.path, onComplete)

            repository.elapsedTime.collect { duration ->
                _uiState.update { state ->
                    state.copy(
                        recordings = state.recordings.map { recording ->
                            if (recording.recording.id == playableRecording.recording.id) {
                                recording.copy(isPlaying = true, elapsedTime = duration)
                            } else {
                                recording.copy(isPlaying = false, elapsedTime = 0L)
                            }
                        })
                }
            }
        }
    }
}
