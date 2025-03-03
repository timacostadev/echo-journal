package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface JournalMediaPlayer {
    fun play(audioFilePath: String, onComplete: () -> Unit)

    fun pause()

    val elapsedTimeFlow: Flow<Long>
}