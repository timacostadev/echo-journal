package com.acostim.echojournal.core.useCase

import com.acostim.echojournal.core.domain.FileManager

class CreateFile(
    private val fileManager: FileManager
) {
    operator fun invoke(): String = fileManager.createAudioFile().absolutePath
}