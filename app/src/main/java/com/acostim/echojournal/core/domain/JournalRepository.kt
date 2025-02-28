package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    val elapsedTime: Flow<Long>
    val elapsedRecordingTime: Flow<Long>
    val topics: Flow<List<Topic>>
    val moodRecordings: Flow<List<MoodRecording>>
    suspend fun upsertMoodRecordings(moodRecording: MoodRecording)
    suspend fun upsertTopic(topic: Topic)
    suspend fun deleteTopic(topic: Topic)
    fun deleteAudioFile(path: String): Boolean
    fun getTotalAudioDuration(path: String): Long
    fun startMoodRecording()
    fun resumeMoodRecording()
    fun pauseMoodRecording()
    fun stopMoodRecording(): String?
    fun playAudio(path: String, onComplete: () -> Unit)
    fun pauseAudio()
}