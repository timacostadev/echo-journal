package com.acostim.echojournal.core.domain

import java.io.File

interface FileManager {
    fun getAudioFile(path: String): File

    fun getTotalDuration(path: String): Long
}
