package com.acostim.echojournal.domain.useCase

import com.acostim.echojournal.domain.FileManager

class CreateFile(
    private val fileManager: FileManager
) {
    operator fun invoke(): String = fileManager.createAudioFile().absolutePath
}