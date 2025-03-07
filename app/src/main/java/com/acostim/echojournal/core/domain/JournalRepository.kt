package com.acostim.echojournal.core.domain

import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    val topics: Flow<List<Topic>>
    val journalEntries: Flow<List<JournalEntry>>
    suspend fun addEntry(entry: JournalEntry)
    suspend fun getJournalEntryById(id: String): JournalEntry?
    suspend fun deleteJournalEntry(entry: JournalEntry)
    suspend fun addTopic(topic: Topic)
    suspend fun deleteTopic(topic: Topic)
}