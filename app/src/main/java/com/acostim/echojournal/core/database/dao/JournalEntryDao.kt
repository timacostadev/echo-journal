package com.acostim.echojournal.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.acostim.echojournal.core.database.model.JournalEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalEntryDao {
    @Query("SELECT * FROM journal_entry ORDER BY createdAt DESC")
    fun getMoodRecordings(): Flow<List<JournalEntryEntity>>

    @Query("SELECT * FROM journal_entry WHERE path=:path")
    suspend fun getMoodRecordingByPath(path: String): JournalEntryEntity?

    @Upsert
    suspend fun upsertMoodRecording(recording: JournalEntryEntity)
}
