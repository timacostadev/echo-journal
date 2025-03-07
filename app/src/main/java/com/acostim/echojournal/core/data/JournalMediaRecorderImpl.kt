package com.acostim.echojournal.core.data

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import com.acostim.echojournal.core.domain.JournalMediaRecorder
import java.io.FileOutputStream

class JournalMediaRecorderImpl(
    private val context: Context,
) : JournalMediaRecorder {
    private var recorder: MediaRecorder? = null

    override fun init(path: String) {
        val recorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(context)
        } else MediaRecorder()

        recorder.apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(FileOutputStream(path).fd)

            prepare()

            this@JournalMediaRecorderImpl.recorder = recorder
        }
    }

    override fun start() {
        Log.d("AudioRecorder", "Starting recording")
        try {
            recorder?.start()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to start recording: ${e.message}")
        }
    }

    override fun pause() {
        Log.d("AudioRecorder", "Pausing recording")

        try {
            Log.d("AudioRecorder", "Pausing recording")
            recorder?.pause()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to pause recording: ${e.message}")
        }
    }

    override fun resume() {
        Log.d("AudioRecorder", "Resuming recording")

        try {
            recorder?.resume()
        } catch (e: Exception) {
            e.printStackTrace()
            throw IllegalStateException("Failed to resume recording: ${e.message}")
        }
    }

    override fun stop() {
        try {
            recorder?.apply {
                stop()
                reset()
                release()
            }
            recorder = null
        } catch (e: Exception) {
            e.printStackTrace()
            resetMediaRecorder()
        }
    }

    private fun resetMediaRecorder() {
        recorder?.release()
        recorder = null
    }
}
