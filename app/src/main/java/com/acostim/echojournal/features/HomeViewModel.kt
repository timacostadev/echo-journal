package com.acostim.echojournal.features

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.core.data.AudioRepository
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.features.components.RecordingState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: AudioRepository,
) : ViewModel() {
    val recordings: StateFlow<List<MoodRecording>> =
        repository
            .getMoodRecordings()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList(),
            )

    private val _recordingState: MutableStateFlow<RecordingState> =
        MutableStateFlow(RecordingState.Idle)
    val recordingState: StateFlow<RecordingState> = _recordingState

    private val _elapsedTime: MutableStateFlow<String> = MutableStateFlow("00:00:00")
    val elapsedTime: StateFlow<String> = _elapsedTime

    fun start() {
        _recordingState.update { RecordingState.Recording }
        repository.startMoodRecording()
        collectElapsedTime()
    }

    private fun collectElapsedTime() {
        viewModelScope.launch {
            repository.getElapsedRecordingTime().collect {
                _elapsedTime.value = it
            }
        }
    }

    fun pause() {
        _recordingState.update { RecordingState.Paused }
        repository.pauseMoodRecording()
    }

    fun resume() {
        _recordingState.update { RecordingState.Recording }
        repository.resumeMoodRecording()
    }

    fun stop() {
        _recordingState.update { RecordingState.Idle }
        repository.stopMoodRecording()
    }
}
