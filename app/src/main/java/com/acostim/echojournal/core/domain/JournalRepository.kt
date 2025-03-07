package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    val topics: Flow<List<Topic>>
    val journalEntries: Flow<List<JournalEntry>>
    suspend fun upsertJournalEntry(entry: JournalEntry)
    suspend fun getJournalEntryById(id: String): JournalEntry?
    suspend fun deleteJournalEntry(entry: JournalEntry)
    suspend fun upsertTopic(topic: Topic)
    suspend fun deleteTopic(topic: Topic)
    suspend fun getTotalAudioDuration(id: String): Long
}