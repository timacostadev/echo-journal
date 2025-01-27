package com.acostim.echojournal.core.data

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.text.format.DateUtils.formatElapsedTime
import android.util.Log
import com.acostim.echojournal.core.database.MoodRecordingEntity
import com.acostim.echojournal.utils.formatElapsedTime
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.File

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
) : AudioRecorderContract {
    private var mediaRecorder: MediaRecorder? = null
    private var isRecording = false
    private var outputFile: String = ""
    private var startTime: Long = 0L
    private var totalElapsedTime: Long = 0L
    private val _elapsedTimeFlow: MutableStateFlow<String> = MutableStateFlow("00:00:00")
    override val elapsedTimeFlow: StateFlow<String> = _elapsedTimeFlow

    private var job: Job? = null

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
            return
        }

        try {
            mediaRecorder?.apply {
                stop()
                release()
            }
            mediaRecorder = null
            isRecording = false

            saveRecording(
                MoodRecordingEntity(
                    path = outputFile,
                    createdAt = System.currentTimeMillis(),
                    duration = totalElapsedTime,
                    title = "", // FIXME
                ),
            )
            stopUpdatingElapsedTime()
            resetElapsedTime()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to stop recording: ${e.message}")
        }
    }

    private fun startUpdatingElapsedTime() {
        job =
            applicationScope.launch {
                while (isRecording) {
                    totalElapsedTime += (System.currentTimeMillis() - startTime)
                    Log.d("TIMM", "totalElapsedTime: $totalElapsedTime")
                    _elapsedTimeFlow.value = totalElapsedTime.formatElapsedTime()
                    delay(1000)
                }
            }
    }

    private fun stopUpdatingElapsedTime() {
        job?.cancel()
        Log.d("TIMM", "cancel coroutine")
    }

    private fun resetElapsedTime() {
        totalElapsedTime = 0L
        _elapsedTimeFlow.value = 0L.formatElapsedTime()
    }
}
