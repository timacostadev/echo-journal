package com.acostim.echojournal.core.data

import android.content.Context

class AudioRepository(private val context: Context) {
    fun getAudioRecordings(): List<String> {
        return context.filesDir
            .walkTopDown()
            .filter { file -> file.isFile && file.path.endsWith(".m4a") }
            .toList()
            .map { it.absolutePath }
    }
}