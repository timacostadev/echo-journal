package com.acostim.echojournal.core.data

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import com.acostim.echojournal.core.domain.JournalMediaRecorder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.FileOutputStream

class JournalMediaRecorderImpl(
    private val context: Context,
) : JournalMediaRecorder {

    companion object {
        private const val SAMPLING_RATE = 44100
        private const val BIT_RATE = 128000
        private const val SMOOTHING_FACTOR = 0.5f
        private const val HISTORY_SIZE = 5
    }

    private var recorder: MediaRecorder? = null
    private var isPaused: Boolean = false
    private var amplitudeJob: Job? = null
    private val _amplitude = MutableStateFlow(0F)
    private var smoothedAmplitude = 0f
    private val amplitudeHistory = mutableListOf<Float>()
    private var dynamicMaxAmplitude = Short.MAX_VALUE.toFloat()




    override fun init(path: String) {
        val recorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(context)
        } else MediaRecorder()

        recorder.apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(FileOutputStream(path).fd)
            setAudioSamplingRate(SAMPLING_RATE)
            setAudioEncodingBitRate(BIT_RATE)

            prepare()

            this@JournalMediaRecorderImpl.recorder = recorder
        }
    }

    override fun start(): StateFlow<Float> {
        recorder?.start()
        isPaused = false

        amplitudeJob?.cancel()

        amplitudeJob = CoroutineScope(Dispatchers.IO).launch {
            while (isActive) {
                val amplitude = recorder?.maxAmplitude?.toFloat() ?: 0f
                val amplitudeSmoothed = smoothAmplitude(amplitude)
                val scaled = scaleAmplitude(amplitudeSmoothed)

                if (scaled > 0) {
                    _amplitude.value = scaled
                }
                delay(100L)
            }
        }
        return _amplitude.asStateFlow()
    }

    override fun pause() {
        isPaused = true
        recorder?.pause()
    }

    override fun resume() {
        isPaused = false
        recorder?.resume()
    }

    override fun stop() {
        amplitudeJob?.cancel() // Stop collecting amplitudes
        recorder?.apply {
            stop()
            reset()
            release()
        }
        recorder = null
    }

    private fun smoothAmplitude(newAmplitude: Float): Float {
        smoothedAmplitude = (SMOOTHING_FACTOR * newAmplitude) + ((1 - SMOOTHING_FACTOR) * smoothedAmplitude)
        return smoothedAmplitude
    }

    private fun scaleAmplitude(newAmplitude: Float): Float {
        amplitudeHistory.add(newAmplitude)
        if(amplitudeHistory.size > HISTORY_SIZE) {
            amplitudeHistory.removeAt(0)
        }

        val newMax = amplitudeHistory.maxOrNull() ?: 1f
        dynamicMaxAmplitude = maxOf(dynamicMaxAmplitude * 0.95f, newMax)

        return ((newAmplitude / dynamicMaxAmplitude) * 100f).coerceAtLeast(5f)
    }
}
