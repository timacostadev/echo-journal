package com.acostim.echojournal.features

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.core.data.AudioPlayer
import com.acostim.echojournal.core.data.AudioRecorderContract
import com.acostim.echojournal.core.data.AudioRepository
import com.acostim.echojournal.features.components.RecordingState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val audioRecorder: AudioRecorderContract,
    private val audioPlayer: AudioPlayer,
    private val audioRepository: AudioRepository
) : ViewModel() {

    private val _recordings: MutableStateFlow<List<Recording>> = MutableStateFlow(emptyList())
    val recordings: StateFlow<List<Recording>> = _recordings

    private val _recordingState: MutableStateFlow<RecordingState> =
        MutableStateFlow(RecordingState.Idle)
    val recordingState: StateFlow<RecordingState> = _recordingState

    private val _elapsedTime: MutableStateFlow<String> = MutableStateFlow("00:00:00")
    val elapsedTime: StateFlow<String> = _elapsedTime

    fun playAudio() {
        val file = audioRepository.getAudioRecordings().first()
        audioPlayer.play(file)
    }

    fun start() {
        _recordingState.update { RecordingState.Recording }
        audioRecorder.start()
        collectElapsedTime()
    }

    private fun collectElapsedTime() {
        viewModelScope.launch {
            audioRecorder.elapsedTimeFlow.collect {
                _elapsedTime.value = it
            }
        }
    }

    fun pause() {
        _recordingState.update { RecordingState.Paused }
        audioRecorder.pause()
    }

    fun resume() {
        _recordingState.update { RecordingState.Recording }
        audioRecorder.resume()
    }

    fun stop() {
        _recordingState.update { RecordingState.Idle }
        audioRecorder.stop()
    }
}

data class Recording(
    val title: String,
    val audio: String,
    val description: String
)