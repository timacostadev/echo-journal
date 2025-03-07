package com.acostim.echojournal.core.data

import android.content.Context
import androidx.core.net.toUri
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.acostim.echojournal.core.domain.JournalMediaPlayer
import com.acostim.echojournal.core.domain.JournalRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class JournalMediaPlayerImpl(
    context: Context,
    private val applicationScope: CoroutineScope,
    private val repository: JournalRepository,
) : JournalMediaPlayer {
    private val exoPlayer = ExoPlayer.Builder(context).build().apply {
        repeatMode = Player.REPEAT_MODE_OFF
    }
    private val _elapsedTimeFlow = MutableStateFlow(0L)
    override val elapsedTimeFlow: StateFlow<Long> = _elapsedTimeFlow
    private var elapsedTimeJob: Job? = null
    private var onCompleteCallback: (() -> Unit)? = null
    private var isPaused: Boolean = false
    private var pausedPosition: Long = 0L

    init {
        exoPlayer.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                when (playbackState) {
                    Player.STATE_READY -> if (exoPlayer.isPlaying) startUpdatingElapsedTime()
                    Player.STATE_ENDED -> resetPlayer()
                }
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                if (!isPlaying && !isPaused) stopUpdatingElapsedTime(false)
            }
        })
    }

    override suspend fun play(id: String, onComplete: () -> Unit) {
        onCompleteCallback = onComplete

        val entry = repository.getJournalEntryById(id)

        entry?.let { entry ->
            val isNewFile = exoPlayer.mediaItemCount == 0 || exoPlayer.currentMediaItem?.localConfiguration?.uri.toString() != entry.path

            if (isNewFile) {
                _elapsedTimeFlow.value = 0L
                pausedPosition = 0L
                isPaused = false

                exoPlayer.setMediaItem(MediaItem.fromUri(entry.path.toUri()))
                exoPlayer.prepare()

                exoPlayer.seekTo(if (isPaused) pausedPosition else 0L)
                exoPlayer.play()
                isPaused = false
            }

        }



    }

    override fun pause() {
        if (exoPlayer.isPlaying) {
            pausedPosition = exoPlayer.currentPosition
            exoPlayer.pause()
            isPaused = true
            stopUpdatingElapsedTime(false)
        }
    }

    private fun startUpdatingElapsedTime() {
        elapsedTimeJob?.cancel()
        elapsedTimeJob = applicationScope.launch(Dispatchers.Main) {
            while (exoPlayer.isPlaying) {
                _elapsedTimeFlow.value = exoPlayer.currentPosition
                delay(100)
            }
        }
    }

    private fun stopUpdatingElapsedTime(reset: Boolean) {
        elapsedTimeJob?.cancel()
        if (reset) _elapsedTimeFlow.value = 0L
    }

    private fun resetPlayer() {
        exoPlayer.stop()
        pausedPosition = 0L
        isPaused = false
        stopUpdatingElapsedTime(true)
        onCompleteCallback?.invoke()
    }
}
