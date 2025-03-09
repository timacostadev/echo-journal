package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface JournalMediaRecorder {
    fun init(path: String)

    fun start(): StateFlow<Float>

    fun pause()

    fun resume()

    fun stop()
}