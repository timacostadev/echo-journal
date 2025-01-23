package com.acostim.echojournal.core.data

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import com.acostim.echojournal.core.database.AudioDao
import com.acostim.echojournal.core.database.MoodRecordingEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File
import java.util.concurrent.TimeUnit

interface AudioRecorderContract {
    fun start()

    fun pause()

    fun resume()

    fun stop(saveRecording: (MoodRecordingEntity) -> Unit)

    val elapsedTimeFlow: StateFlow<String>
}

class AudioRecorder(
    private val context: Context,
    private val applicationScope: CoroutineScope,
    private val audioDao: AudioDao,
) : AudioRecorderContract {
    private var mediaRecorder: MediaRecorder? = null
    private var isRecording = false
    private var outputFile: String = ""
    private var startTime: Long = 0L
    private var totalElapsedTime: Long = 0L
    private val _elapsedTimeFlow: MutableStateFlow<String> = MutableStateFlow("00:00:00")
    override val elapsedTimeFlow: StateFlow<String> = _elapsedTimeFlow

    override fun start() {
        Log.d("AudioRecorder", "Starting recording")
        if (isRecording) {
            throw IllegalStateException("Recording is already in progress")
        }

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
            startUpdatingElapsedTime()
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
            totalElapsedTime += System.currentTimeMillis() - startTime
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
            startUpdatingElapsedTime()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to resume recording: ${e.message}")
        }
    }

    override fun stop(saveRecording: (MoodRecordingEntity) -> Unit) {
        Log.d("AudioRecorder", "Stopping recording")
        if (!isRecording) {
            throw IllegalStateException("No recording is currently active")
        }

        try {
            mediaRecorder?.apply {
                stop()
                release()
            }
            mediaRecorder = null
            stopUpdatingElapsedTime()
            resetElapsedTime()
            isRecording = false

            saveRecording(
                MoodRecordingEntity(
                    path = outputFile,
                    addedTimestamp = System.currentTimeMillis(),
                    duration = "",
                    title = "",
                ),
            )
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to stop recording: ${e.message}")
        }
    }

    private fun startUpdatingElapsedTime() {
        applicationScope.launch {
            while (isRecording) {
                val currentElapsedTime = totalElapsedTime + (System.currentTimeMillis() - startTime)
                Log.d("AudioRecorder", "Elapsed time: ${formatElapsedTime(currentElapsedTime)}")
                _elapsedTimeFlow.value = formatElapsedTime(currentElapsedTime)
                delay(1000)
            }
        }
    }

    private fun stopUpdatingElapsedTime() {
        applicationScope.coroutineContext.cancelChildren()
    }

    private fun resetElapsedTime() {
        totalElapsedTime = 0L
        _elapsedTimeFlow.value = formatElapsedTime(0L)
    }

    private fun formatElapsedTime(milliseconds: Long): String {
        val hours = TimeUnit.MILLISECONDS.toHours(milliseconds)
        val minutes = TimeUnit.MILLISECONDS.toMinutes(milliseconds) % 60
        val seconds = TimeUnit.MILLISECONDS.toSeconds(milliseconds) % 60
        return String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }
}
