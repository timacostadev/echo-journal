package com.acostim.echojournal.core.data

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import com.acostim.echojournal.core.domain.JournalMediaRecorder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File

class JournalMediaRecorderImpl(
    private val context: Context,
    private val applicationScope: CoroutineScope,
) : JournalMediaRecorder {
    private var mediaRecorder: MediaRecorder? = null
    private var isRecording = false
    private var outputFile: String = ""
    private var startTime: Long = 0L
    private val _elapsedTimeFlow: MutableStateFlow<Long> = MutableStateFlow(0L)
    override val elapsedTimeFlow: StateFlow<Long> = _elapsedTimeFlow

    private var job: Job? = null

    override fun start() {
        Log.d("AudioRecorder", "Starting recording")

        outputFile =
            File(context.filesDir, "recording_${System.currentTimeMillis()}.m4a").absolutePath

        mediaRecorder =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context).apply {
                    setAudioSource(MediaRecorder.AudioSource.MIC)
                    setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                    setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                    setOutputFile(outputFile)
                }
            } else {
                MediaRecorder().apply {
                    setAudioSource(MediaRecorder.AudioSource.MIC)
                    setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                    setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                    setOutputFile(outputFile)
                }
            }

        try {
            Log.d("AudioRecorder", "Preparing recording")
            mediaRecorder?.prepare()
            mediaRecorder?.start()
            isRecording = true
            startTime = System.currentTimeMillis()
            updateElapsedTime()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to start recording: ${e.message}")
        }
    }

    override fun pause() {
        Log.d("AudioRecorder", "Pausing recording")

        try {
            Log.d("AudioRecorder", "Pausing recording")
            mediaRecorder?.pause()
            stopUpdatingElapsedTime()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to pause recording: ${e.message}")
        }
    }

    override fun resume() {
        Log.d("AudioRecorder", "Resuming recording")

        try {
            mediaRecorder?.resume()
            isRecording = true
            startTime = System.currentTimeMillis()
            updateElapsedTime()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to resume recording: ${e.message}")
        }
    }

    override fun stop(): String? {
        Log.d("AudioRecorder", "Stopping recording")
        if (!isRecording) {
            return null
        }

        try {
            mediaRecorder?.apply {
                stop()
                release()
            }
            mediaRecorder = null
            isRecording = false
            stopUpdatingElapsedTime()
            resetElapsedTime()
        } catch (e: Exception) {
            e.printStackTrace()
            resetMediaRecorder()
        }

        return outputFile
    }

    private fun resetMediaRecorder() {
        mediaRecorder?.release()
        mediaRecorder = null
        isRecording = false
    }

    private fun updateElapsedTime() {
        job?.cancel()
        job = applicationScope.launch {
            while (isRecording) {
                val currentTime = System.currentTimeMillis()
                val elapsedTime = currentTime - startTime
                _elapsedTimeFlow.value = elapsedTime
                Log.d("TIMM", "Elapsed Time: $elapsedTime ms") // Debugging
                delay(100) // Update every 100ms for accurate milliseconds tracking
            }
        }
    }

    private fun stopUpdatingElapsedTime() {
        job?.cancel()
    }

    private fun resetElapsedTime() {
        _elapsedTimeFlow.value = 0L
    }
}
