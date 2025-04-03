package com.acostim.echojournal.domain

import com.acostim.echojournal.domain.model.Entry
import com.acostim.echojournal.domain.model.Topic
import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    val topics: Flow<List<Topic>>
    val journalEntries: Flow<List<Entry>>
    suspend fun addEntry(entry: Entry)
    suspend fun getEntryById(id: String): Entry?
    suspend fun deleteEntry(entry: Entry)
    suspend fun addTopic(topic: Topic)
    suspend fun deleteTopic(topic: Topic)
}