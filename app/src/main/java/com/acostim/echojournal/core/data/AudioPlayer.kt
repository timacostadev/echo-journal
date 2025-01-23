package com.acostim.echojournal.core.data

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

fun interface AudioPlayerContract {
    fun play(audioFilePath: String)
}

class AudioPlayer(
    context: Context,
): AudioPlayerContract {
    private val exoPlayer = ExoPlayer.Builder(context).build()

    override fun play(audioFilePath: String) {
        val uri = Uri.parse(audioFilePath)
        val mediaItem = MediaItem.fromUri(uri)

        exoPlayer.apply {
            setMediaItem(mediaItem)
            prepare()
            play()
        }
    }
}