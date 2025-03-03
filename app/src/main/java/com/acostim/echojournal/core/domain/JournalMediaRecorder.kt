package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.StateFlow

interface JournalMediaRecorder {
    val elapsedTimeFlow: StateFlow<Long>

    fun start()

    fun pause()

    fun resume()

    fun stop(): String?
}