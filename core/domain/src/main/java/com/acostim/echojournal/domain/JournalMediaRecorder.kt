package com.acostim.echojournal.domain

import kotlinx.coroutines.flow.StateFlow

interface JournalMediaRecorder {
    fun init(path: String)

    fun start(): StateFlow<Float>

    fun pause()

    fun resume()

    fun stop()
}