package com.acostim.echojournal.core.data

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

interface AudioPlayerContract {
    fun play(audioFilePath: String)

    fun stop()

    val elapsedTimeFlow: Flow<Long>
}

class AudioPlayer(
    context: Context,
    private val applicationScope: CoroutineScope,
) : AudioPlayerContract {
    private val exoPlayer = ExoPlayer.Builder(context).build()
    private val _elapsedTimeFlow = MutableStateFlow(0L)
    override val elapsedTimeFlow: StateFlow<Long>
        get() = _elapsedTimeFlow
    private var elapsedTimeJob: Job? = null

    override fun play(audioFilePath: String) {
        val uri = Uri.parse(audioFilePath)
        val mediaItem = MediaItem.fromUri(uri)

        exoPlayer.apply {
            setMediaItem(mediaItem)
            prepare()
            play()
        }

        startUpdatingElapsedTime()
    }

    override fun stop() {
        exoPlayer.stop()
        stopUpdatingElapsedTime()
    }

    private fun startUpdatingElapsedTime() {
        elapsedTimeJob =
            applicationScope.launch {
                while (exoPlayer.isPlaying) {
                    _elapsedTimeFlow.value = exoPlayer.currentPosition
                    delay(1000)
                }
            }
    }

    private fun stopUpdatingElapsedTime() {
        elapsedTimeJob?.cancel()
        _elapsedTimeFlow.value = 0L
    }
}
