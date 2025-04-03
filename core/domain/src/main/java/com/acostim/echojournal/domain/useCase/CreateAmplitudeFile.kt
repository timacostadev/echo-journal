package com.acostim.echojournal.domain.useCase

import com.acostim.echojournal.domain.FileManager

class CreateAmplitudesFile(
    private val fileManager: FileManager
) {
    operator fun invoke(audioAmplitudes: List<Float>) {
        fileManager.createAmplitudesFile(audioAmplitudes)
    }
}