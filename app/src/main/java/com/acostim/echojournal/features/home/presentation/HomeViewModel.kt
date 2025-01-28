package com.acostim.echojournal.features.home.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.features.home.data.HomeRepository
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: HomeRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    fun onAction(action: HomeAction) {
        when (action) {
            HomeAction.OnRequestRecordAudioPermission -> {

            }

            HomeAction.OnStartRecording -> {
                startRecording()
            }

            HomeAction.OnPauseRecording -> {
                stopRecording()
            }

            HomeAction.OnResumeRecording -> {
                resumeRecording()
            }


            HomeAction.OnStopRecording -> {
                stopRecording()
            }

            HomeAction.OnDismissBottomSheet -> {

            }

            HomeAction.OnRecordAudioPermissionGranted -> {
                _uiState.update { it.copy(canRecord = true) }
            }
        }
    }

    fun startRecording() {
        viewModelScope.launch {
            Log.d("TIMM", "startRecording")
            _uiState.value = _uiState.value.copy(recordingState = RecordingState.Recording)
            repository.startMoodRecording()
        }
    }

    fun pauseRecording() {
        viewModelScope.launch {
            Log.d("TIMM", "pauseRecording")
            _uiState.value = _uiState.value.copy(recordingState = RecordingState.Paused)
            repository.pauseMoodRecording()
        }
    }

    fun resumeRecording() {
        viewModelScope.launch {
            Log.d("TIMM", "stopRecording")
            _uiState.value = _uiState.value.copy(recordingState = RecordingState.Recording)
            repository.resumeMoodRecording()
        }
    }

    fun stopRecording() {
        viewModelScope.launch {
            Log.d("TIMM", "stopRecording")
            _uiState.value = _uiState.value.copy(recordingState = RecordingState.Idle)
            repository.stopMoodRecording()
        }
    }

    fun playRecording(path: String) {
        viewModelScope.launch {
            repository.play(path)
        }
    }
}
