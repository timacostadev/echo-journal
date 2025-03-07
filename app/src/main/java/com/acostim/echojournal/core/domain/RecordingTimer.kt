package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.StateFlow

interface RecordingTimer {
    val millis: StateFlow<Long>
    fun start()
    fun pause()
    fun reset()
}