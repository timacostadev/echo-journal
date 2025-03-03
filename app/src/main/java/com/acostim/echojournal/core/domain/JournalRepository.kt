package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    val topics: Flow<List<Topic>>
    val moodRecordings: Flow<List<JournalE>>
    suspend fun upsertMoodRecordings(moodRecording: JournalE)
    suspend fun upsertTopic(topic: Topic)
    suspend fun deleteTopic(topic: Topic)
    fun deleteAudioFile(path: String): Boolean
    fun getTotalAudioDuration(path: String): Long
}