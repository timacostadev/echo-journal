package com.acostim.echojournal.core.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodRecordingDao {
    @Query("SELECT * FROM mood_recording")
    fun getMoodRecordings(): Flow<List<MoodRecordingEntity>>

    @Query("SELECT * FROM mood_recording WHERE path=:path")
    suspend fun getMoodRecordingByPath(path: String): MoodRecordingEntity?

    @Upsert
    suspend fun upsertMoodRecording(recording: MoodRecordingEntity)
}
