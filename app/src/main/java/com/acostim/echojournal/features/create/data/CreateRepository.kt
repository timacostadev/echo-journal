package com.acostim.echojournal.features.create.data

import com.acostim.echojournal.core.data.AudioPlayer
import com.acostim.echojournal.core.database.MoodRecordingDao
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.features.home.data.toEntity

class CreateRepository(
    private val fileManager: FileManager,
    private val audioPlayer: AudioPlayer,
    private val dao: MoodRecordingDao,
) {

    val elapsedTime = audioPlayer.elapsedTimeFlow

    suspend fun upsertMoodRecordings(moodRecording: MoodRecording) {
        dao.upsertMoodRecording(moodRecording.toEntity())
    }

    fun getTotalAudioDuration(path: String): Long {
        return fileManager.getTotalDuration(path)
    }

    fun playAudio(path: String, onComplete: () -> Unit) {
        audioPlayer.play(path, onComplete)
    }
}
