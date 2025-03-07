package com.acostim.echojournal.core.domain

interface JournalMediaRecorder {
    fun init(path: String)

    fun start()

    fun pause()

    fun resume()

    fun stop()
}