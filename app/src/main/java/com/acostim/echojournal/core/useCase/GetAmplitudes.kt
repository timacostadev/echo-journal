package com.acostim.echojournal.core.useCase

import com.acostim.echojournal.core.domain.FileManager

class GetAmplitudes(
    private val fileManager: FileManager
) {
    operator fun invoke(): List<Float> {
        return fileManager.getAmplitudes()
    }
}