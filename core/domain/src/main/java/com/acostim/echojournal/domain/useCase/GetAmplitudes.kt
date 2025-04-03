package com.acostim.echojournal.domain.useCase

import com.acostim.echojournal.domain.FileManager

class GetAmplitudes(
    private val fileManager: FileManager
) {
    operator fun invoke(): List<Float> {
        return fileManager.getAmplitudes()
    }
}