package com.acostim.echojournal.core.domain

import java.io.File

interface FileManager {
    fun createAudioFile(): File

    fun getAudioFile(path: String): File

    fun deleteAudioFile(path: String): Boolean

    fun createAmplitudesFile(amplitudes: List<Float>)

    fun getAmplitudes(): List<Float>

    fun getTotalDuration(path: String): Long
}
