package com.acostim.echojournal.core.data

import android.content.Context
import com.acostim.echojournal.core.database.AudioDao
import kotlinx.coroutines.flow.StateFlow

class AudioRepository(
    private val context: Context,
    private val audioRecorder: AudioRecorder,
    private val audioDao: AudioDao,
) {
    fun getAudioFilePaths(): List<String> =
        context.filesDir
            .listFiles { _, name -> name.endsWith(".m4a") }
            ?.map { it.absolutePath }
            .orEmpty()

    fun getElapsedTime(): StateFlow<String> {
        return audioRecorder.elapsedTimeFlow
    }

    fun startMoodRecording() {
        audioRecorder.start()
    }

    fun resumeMoodRecording() {
        audioRecorder.resume()
    }

    fun pauseMoodRecording() {
        audioRecorder.pause()
    }

    fun stopMoodRecording() {
        audioRecorder.stop {
            audioDao.upsertMoodRecording(it)
        }
    }
}
