package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface MediaPlayer {
    fun play(audioFilePath: String, onComplete: () -> Unit)

    fun pause()

    val elapsedTimeFlow: Flow<Long>
}