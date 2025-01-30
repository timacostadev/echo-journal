package com.acostim.echojournal.core.data

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import androidx.core.net.toUri

interface AudioPlayerContract {
    fun play(audioFilePath: String, onComplete: () -> Unit)

    fun stop()

    val elapsedTimeFlow: Flow<Long>
}

class AudioPlayer(
    context: Context,
    private val applicationScope: CoroutineScope,
) : AudioPlayerContract {
    private val exoPlayer = ExoPlayer.Builder(context).build()
    private val _elapsedTimeFlow = MutableStateFlow(0L)
    override val elapsedTimeFlow: StateFlow<Long> = _elapsedTimeFlow
    private var elapsedTimeJob: Job? = null
    private var onCompleteCallback: (() -> Unit)? = null

    init {
        exoPlayer.addListener(
            object : Player.Listener {
                override fun onPlaybackStateChanged(playbackState: Int) {
                    when (playbackState) {
                        Player.STATE_READY -> {
                            if (exoPlayer.isPlaying) {
                                startUpdatingElapsedTime()
                            }
                        }

                        Player.STATE_ENDED -> {
                            stopUpdatingElapsedTime()
                            onCompleteCallback?.invoke()
                        }
                    }
                }

                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    if (!isPlaying) {
                        stopUpdatingElapsedTime()
                    }
                }
            },
        )
    }

    override fun play(audioFilePath: String, onComplete: () -> Unit) {
        val uri = audioFilePath.toUri()
        val mediaItem = MediaItem.fromUri(uri)

        onCompleteCallback = onComplete

        exoPlayer.apply {
            setMediaItem(mediaItem)
            prepare()
            play()
        }
    }

    override fun stop() {
        exoPlayer.stop()
    }

    private fun startUpdatingElapsedTime() {
        elapsedTimeJob =
            applicationScope.launch(Dispatchers.Main) {
                while (exoPlayer.isPlaying) {
                    _elapsedTimeFlow.value = exoPlayer.currentPosition
                    delay(100)
                }
            }
    }

    private fun stopUpdatingElapsedTime() {
        elapsedTimeJob?.cancel()
        _elapsedTimeFlow.value = 0L
    }
}
