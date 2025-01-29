package com.acostim.echojournal.features.home.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.features.home.data.HomeRepository
import com.acostim.echojournal.features.home.presentation.state.HomeAction
import com.acostim.echojournal.features.home.presentation.state.HomeEvent
import com.acostim.echojournal.features.home.presentation.state.HomeUiState
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: HomeRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    private val _events: Channel<HomeEvent> = Channel()
    val events = _events.receiveAsFlow()

    private var newRecordingPath: String? = null

    init {
        repository.elapsedRecordingTime.onEach { duration ->
            _uiState.update {
                it.copy(recordingDuration = duration)
            }
        }.launchIn(viewModelScope)
    }

    fun onAction(action: HomeAction) {
        when (action) {
            HomeAction.OnStartRecording -> {
                startRecording()
            }

            HomeAction.OnPauseRecording -> {
                pauseRecording()
            }

            HomeAction.OnResumeRecording -> {
                resumeRecording()
            }

            HomeAction.OnStopRecording -> {
                viewModelScope.launch {
                    newRecordingPath = stopRecording()
                    Log.d("TIMM", "newRecordingPath: $newRecordingPath")
                    newRecordingPath?.let {
                        _events.send(HomeEvent.OnNavigateToCreateMood(it))
                    }
                }
            }

            is HomeAction.OnToggleBottomSheet -> {
                _uiState.update { it.copy(onToggleBottomSheet = action.isShown) }
            }
        }
    }

    private fun startRecording() {
        viewModelScope.launch {
            Log.d("TIMM", "startRecording")
            repository.startMoodRecording()
            _uiState.update { it.copy(recordingState = RecordingState.Recording) }
        }
    }

    private fun pauseRecording() {
        viewModelScope.launch {
            Log.d("TIMM", "pauseRecording")
            _uiState.value = _uiState.value.copy(recordingState = RecordingState.Paused)
            repository.pauseMoodRecording()
        }
    }

    private fun resumeRecording() {
        viewModelScope.launch {
            Log.d("TIMM", "stopRecording")
            _uiState.value = _uiState.value.copy(recordingState = RecordingState.Recording)
            repository.resumeMoodRecording()
        }
    }

    private fun stopRecording(): String? {
        viewModelScope.launch {
            Log.d("TIMM", "stopRecording")
            _uiState.value = _uiState.value.copy(recordingState = RecordingState.Idle)
        }
        return repository.stopMoodRecording().also {
            Log.d("TIMM", "$it")
        }
    }

    fun playRecording(path: String) {
        viewModelScope.launch {
            repository.play(path)
        }
    }
}
