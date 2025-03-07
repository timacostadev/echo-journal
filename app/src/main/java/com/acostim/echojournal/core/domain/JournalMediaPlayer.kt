package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface JournalMediaPlayer {
    suspend fun play(id: String, onComplete: () -> Unit)

    fun pause()

    val elapsedTimeFlow: Flow<Long>
}