package com.acostim.echojournal.core.useCase

import com.acostim.echojournal.core.domain.FileManager

class CreateAmplitudesFile(
    private val fileManager: FileManager
) {
    operator fun invoke(audioAmplitudes: List<Float>) {
        fileManager.createAmplitudesFile(audioAmplitudes)
    }
}