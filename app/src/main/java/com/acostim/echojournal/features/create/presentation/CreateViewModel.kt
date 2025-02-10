package com.acostim.echojournal.features.create.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.data.CreateRepository
import com.acostim.echojournal.features.create.presentation.state.CreateAction
import com.acostim.echojournal.features.create.presentation.state.CreateUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateViewModel(
    private val repository: CreateRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<CreateUiState> = MutableStateFlow(CreateUiState())

    private var filePath: String? = null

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
                it.copy(topics = topics)
            }
        }.launchIn(viewModelScope)
    }

    val uiState: StateFlow<CreateUiState> =
        _uiState
            .onStart {
                loadAudioFileDuration()
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = CreateUiState(),
            )

    private fun loadAudioFileDuration() {
        filePath?.let { path ->
            val duration = repository.getTotalAudioDuration(path)
            _uiState.update { it.copy(totalDuration = duration) }
        }
    }

    fun onAction(action: CreateAction) {
        when (action) {
            CreateAction.OnMoodSelection -> {
                _uiState.update { it.copy(isMoodSelectorVisible = true) }
            }

            is CreateAction.UpdateTitle -> {
                _uiState.update {
                    it.copy(title = action.text)
                }
            }

            is CreateAction.PlayPauseAudio -> {
                _uiState.update { it.copy(isPlaying = action.isPlaying) }
                filePath?.let { filePath ->
                    if (action.isPlaying) {
                        repository.playAudio(path = filePath, onComplete = {
                            _uiState.update { it.copy(isPlaying = false) }
                        })
                    } else {
                        //repository.stopAudio(it)
                    }
                }
            }

            is CreateAction.UpdateNewTopicName -> {
                _uiState.update {
                    it.copy(newTopicName = action.topicName)
                }
            }

            is CreateAction.AddNewTopic -> {
                viewModelScope.launch {
                    repository.upsertTopic(Topic(name = action.topicName))
                    _uiState.update { it.copy(newTopicName = "") }
                }
            }

            is CreateAction.DeleteTopic -> {
                viewModelScope.launch {
                    repository.deleteTopic(action.topic)
                }
            }

            is CreateAction.UpdateDescription -> {
                _uiState.update {
                    it.copy(description = action.description)
                }
            }
        }
    }
}