package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface JournalMediaPlayer {
    val elapsedTimeFlow: Flow<Long>

    suspend fun play(filePath: String, onComplete: () -> Unit)

    fun pause()

    fun reset()
}