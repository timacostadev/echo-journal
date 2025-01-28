package com.acostim.echojournal.features.create.data

import com.acostim.echojournal.core.database.MoodRecordingDao
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.features.home.data.toEntity
import java.io.File

class CreateRepository(
    private val fileManager: FileManager,
    private val dao: MoodRecordingDao,
) {
    suspend fun upsertMoodRecordings(moodRecording: MoodRecording) {
        dao.upsertMoodRecording(moodRecording.toEntity())
    }

    fun getMoodRecordingFilePath(path: String): File = fileManager.getAudioFile(path)

    fun getTotalDuration(path: String): Long = fileManager.getTotalDuration(path)
}
