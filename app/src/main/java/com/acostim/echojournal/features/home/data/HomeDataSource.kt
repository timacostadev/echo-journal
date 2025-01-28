package com.acostim.echojournal.features.home.data

import com.acostim.echojournal.core.database.MoodRecordingDao
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.features.home.domain.LocalDataSource

class HomeDataSource(
    private val dao: MoodRecordingDao,
) : LocalDataSource {
    override suspend fun upsertMoodRecordinds(moodRecording: MoodRecording) {
        dao.upsertMoodRecording(moodRecording.toEntity())
    }
}
