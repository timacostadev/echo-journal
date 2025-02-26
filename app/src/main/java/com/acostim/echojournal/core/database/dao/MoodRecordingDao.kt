package com.acostim.echojournal.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.acostim.echojournal.core.database.model.MoodRecordingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodRecordingDao {
    @Query("SELECT * FROM mood_recording ORDER BY createdAt DESC")
    fun getMoodRecordings(): Flow<List<MoodRecordingEntity>>

    @Query("SELECT * FROM mood_recording WHERE path=:path")
    suspend fun getMoodRecordingByPath(path: String): MoodRecordingEntity?

    @Upsert
    suspend fun upsertMoodRecording(recording: MoodRecordingEntity)
}
