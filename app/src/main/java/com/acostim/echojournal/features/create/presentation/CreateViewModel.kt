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
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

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

            is CreateAction.UpdateTitle -> {
                _uiState.update {
                    it.copy(title = action.text)
                }
            }

            is CreateAction.UpdateTopic -> {
                _uiState.update {
                    it.copy(newTopic = action.topicName)
                    //it.copy(topics = listOf(Topic(name = action.topicName)))
                }
            }
        }
    }
}