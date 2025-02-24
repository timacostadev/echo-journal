package com.acostim.echojournal.features.create.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.data.CreateRepository
import com.acostim.echojournal.features.create.domain.SelectableMood
import com.acostim.echojournal.features.create.presentation.state.CreateAction
import com.acostim.echojournal.features.create.presentation.state.CreateEvent
import com.acostim.echojournal.features.create.presentation.state.CreateUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateViewModel(
    private val repository: CreateRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<CreateUiState> = MutableStateFlow(CreateUiState())
    val uiState: StateFlow<CreateUiState> =
        _uiState
            .onStart {
                loadAudioFileDuration()
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = CreateUiState(),
            )

    private val _events = Channel<CreateEvent>()
    val events = _events.receiveAsFlow()

    private var filePath: String? = null
    private val availableMoods = listOf(
        SelectableMood(
            type = MoodType.STRESSED,
            offImage = R.drawable.mood_stressed_active_off,
            onImage = R.drawable.mood_stressed_active_on,
            title = R.string.stressed,
        ),
        SelectableMood(
            type = MoodType.SAD,
            offImage = R.drawable.mood_sad_active_off,
            onImage = R.drawable.mood_sad_active_on,
            title = R.string.sad,
        ),
        SelectableMood(
            type = MoodType.NEUTRAL,
            offImage = R.drawable.mood_neutral_active_off,
            onImage = R.drawable.mood_neutral_active_on,
            title = R.string.neutral,
        ),
        SelectableMood(
            type = MoodType.PEACEFUL,
            offImage = R.drawable.mood_peaceful_active_off,
            onImage = R.drawable.mood_peaceful_active_on,
            title = R.string.peaceful,
        ),
        SelectableMood(
            type = MoodType.EXCITED,
            offImage = R.drawable.mood_excited_off,
            onImage = R.drawable.mood_excited_active_on,
            title = R.string.excited,
        )
    )

    private var isPlaying = false

    fun onArgumentReceived(arg: String) {
        filePath = arg
    }

    init {
        repository.elapsedTime.onEach { elapsedTime ->
            _uiState.update {
                it.copy(elapsedTime = elapsedTime)
            }
        }.launchIn(viewModelScope)

        repository.topics.onEach { topics ->
            _uiState.update {
                it.copy(allTopics = topics)
            }
        }.launchIn(viewModelScope)

        _uiState.update {
            it.copy(
                availableMoods = availableMoods,
            )
        }
    }

    private fun loadAudioFileDuration() {
        filePath?.let { path ->
            val duration = repository.getTotalAudioDuration(path)
            _uiState.update { it.copy(totalDuration = duration) }
        }
    }

    fun onAction(action: CreateAction) {
        when (action) {
            is CreateAction.OnMoodSelection -> {
                _uiState.update { it.copy(newTopicName = "") }
                _uiState.update { it.copy(isMoodSelectorVisible = action.isVisible) }

                if (!action.isVisible) {
                    _uiState.update { it.copy(selectedMood = null) }
                }
            }

            is CreateAction.OnSelectedMood -> {
                _uiState.update {
                    it.copy(
                        selectedMood = action.mood
                    )
                }
            }

            CreateAction.OnConfirmMood -> {
                _uiState.update {
                    it.copy(
                        isMoodSelectorVisible = false
                    )
                }
            }

            is CreateAction.UpdateTitle -> {
                _uiState.update {
                    it.copy(title = action.text)
                }
            }

            is CreateAction.PlayPauseAudio -> {
                isPlaying = !isPlaying
                _uiState.update { it.copy(isPlaying = isPlaying) }
                filePath?.let { filePath ->
                    if (isPlaying) {
                        repository.playAudio(
                            path = filePath,
                            onComplete = {
                                isPlaying = false
                                _uiState.update { it.copy(isPlaying = isPlaying) }
                            }
                        )
                    } else {
                        isPlaying = false
                        repository.pauseAudio()
                        _uiState.update { it.copy(isPlaying = isPlaying) }
                    }
                }
            }

            is CreateAction.UpdateNewTopicName -> {
                _uiState.update {
                    it.copy(newTopicName = action.topicName)
                }
            }

            is CreateAction.AddNewTopicToSelection -> {
                _uiState.update { it.copy(newTopicName = "") }
                _uiState.update {
                    it.copy(
                        selectedTopics = it.selectedTopics.toMutableList().apply {
                            add(action.topic)
                        }
                    )
                }
            }

            is CreateAction.AddNewTopic -> {
                viewModelScope.launch {
                    repository.upsertTopic(Topic(name = action.topicName))
                    _uiState.update { it.copy(newTopicName = "") }
                    _uiState.update {
                        it.copy(
                            selectedTopics = it.selectedTopics.toMutableList().apply {
                                add(Topic(name = action.topicName))
                            }
                        )
                    }
                }
            }

            is CreateAction.DeleteTopic -> {
                viewModelScope.launch {
                    repository.deleteTopic(action.topic)
                    repository.topics.collect { topics ->
                        _uiState.update {
                            it.copy(
                                selectedTopics = it.selectedTopics.filter { topic ->
                                    topics.contains(
                                        topic
                                    )
                                }
                            )
                        }
                    }
                }
            }

            is CreateAction.UpdateDescription -> {
                _uiState.update {
                    it.copy(description = action.description)
                }
            }

            is CreateAction.OnShowExitDialog -> {
                _uiState.update { it.copy(shouldShowExitDialog = action.show) }
            }

            is CreateAction.OnExitScreen -> {
                viewModelScope.launch {
                    _uiState.update { it.copy(shouldShowExitDialog = false) }

                    filePath?.let {
                        repository.deleteAudioFile(it)
                    }

                    _events.send(CreateEvent.OnNavigateBack)
                }
            }

            is CreateAction.OnSaveMoodEntry -> {
                viewModelScope.launch {
                    if (validateInputs(
                            title = _uiState.value.title,
                            description = _uiState.value.description,
                            moodType = _uiState.value.selectedMood?.type,
                            topics = _uiState.value.allTopics
                        )
                    ) {
                        filePath?.let {
                            repository.upsertMoodRecordings(
                                MoodRecording(
                                    path = filePath!!,
                                    title = _uiState.value.title,
                                    description = _uiState.value.description,
                                    mood = _uiState.value.selectedMood!!.type,
                                    topics = _uiState.value.allTopics,
                                    createdAt = System.currentTimeMillis(),
                                    duration = repository.getTotalAudioDuration(filePath!!)
                                )
                            )
                        }
                        _events.send(CreateEvent.OnNavigateToTopics)
                    }
                }
            }
        }
    }

    private fun validateInputs(
        title: String,
        description: String,
        moodType: MoodType?,
        topics: List<Topic>
    ): Boolean {
        val isTitleValid = title.isNotBlank()
        val isDescriptionValid = description.isNotBlank()
        val isMoodTypeValid = moodType != null
        val isTopicsValid = topics.isNotEmpty()

        return isTitleValid && isDescriptionValid && isMoodTypeValid && isTopicsValid
    }
}
