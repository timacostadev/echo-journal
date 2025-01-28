package com.acostim.echojournal.features.home.domain

import com.acostim.echojournal.core.domain.MoodRecording

interface LocalDataSource {
    suspend fun upsertMoodRecordinds(moodRecording: MoodRecording)
}
