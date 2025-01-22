package com.acostim.echojournal.core.data

import android.content.Context
import com.acostim.echojournal.core.database.AudioDao

class AudioRepository(
    private val context: Context,
    private val audioDao: AudioDao,
) {
    fun getAudioFilePaths(): List<String> =
        context.filesDir
            .listFiles { _, name -> name.endsWith(".m4a") }
            ?.map { it.absolutePath }
            .orEmpty()
}
