package com.acostim.echojournal.core.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import com.acostim.echojournal.core.database.model.JournalEntryEntity
import com.acostim.echojournal.core.domain.JournalEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalEntryDao {
    @Query("SELECT * FROM journal_entry ORDER BY createdAt DESC")
    fun getAllJournalEntries(): Flow<List<JournalEntryEntity>>

    @Query("SELECT * FROM journal_entry WHERE id = :id")
    suspend fun getJournalEntryById(id: String): JournalEntryEntity?

    @Delete
    suspend fun deleteJournalEntry(entry: JournalEntryEntity)

    @Upsert
    suspend fun upsertJournalEntry(recording: JournalEntryEntity)
}
