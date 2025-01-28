package com.acostim.echojournal.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.features.home.data.HomeRepository
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class HomeUiState(
    val recordings: List<MoodRecording> = emptyList(),
    val currentRecordingState: RecordingState = RecordingState.Idle,
    val elapsedRecordingTime: String = "00:00:00",
    val elapsedPlayingTime: Long = 0L,
)

class HomeViewModel(
    private val repository: HomeRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        viewModelScope.launch {
            combine(
                repository.getMoodRecordings(),
                repository.getElapsedRecordingTime(),
                repository.getElapsedPlayingTime(),
            ) { recordings, elapsedRecordingTime, elapsedPlayingTime ->
                HomeUiState(
                    recordings = recordings,
                    elapsedRecordingTime = elapsedRecordingTime,
                    elapsedPlayingTime = elapsedPlayingTime,
                    currentRecordingState = _uiState.value.currentRecordingState,
                )
            }.collect { newState ->
                _uiState.value = newState
            }
        }
    }

    fun startRecording() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(currentRecordingState = RecordingState.Recording)
            repository.startMoodRecording()
        }
    }

    fun pauseRecording() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(currentRecordingState = RecordingState.Paused)
            repository.pauseMoodRecording()
        }
    }

    fun resumeRecording() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(currentRecordingState = RecordingState.Recording)
            repository.resumeMoodRecording()
        }
    }

    fun stopRecording() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(currentRecordingState = RecordingState.Idle)
            repository.stopMoodRecording()
        }
    }

    fun playRecording(path: String) {
        viewModelScope.launch {
            repository.play(path)
        }
    }
}
