package com.acostim.echojournal.core.data

import com.acostim.echojournal.core.database.dao.JournalEntryDao
import com.acostim.echojournal.core.database.dao.TopicDao
import com.acostim.echojournal.core.database.mapper.toEntity
import com.acostim.echojournal.core.database.mapper.toModel
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.JournalEntry
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.Topic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class JournalRepositoryImpl(
    private val fileManager: FileManager,
    private val journalEntryDao: JournalEntryDao,
    private val topicDao: TopicDao,
) : JournalRepository {

    override val topics: Flow<List<Topic>> = topicDao.getTopics().map { entities ->
        entities.map {
            it.toModel()
        }
    }

    override val journalEntries: Flow<List<JournalEntry>> =
        journalEntryDao.getAllJournalEntries().map { moodRecordingEntities ->
            moodRecordingEntities.map {
                it.toModel()
            }
        }

    override suspend fun upsertJournalEntry(entry: JournalEntry) {
        journalEntryDao.upsertJournalEntry(entry.toEntity())
    }

    override suspend fun getJournalEntryById(id: String): JournalEntry? {
        return journalEntryDao.getJournalEntryById(id)?.toModel()
    }

    override suspend fun deleteJournalEntry(entry: JournalEntry) {
        fileManager.deleteAudioFile(entry.path)
        journalEntryDao.deleteJournalEntry(entry.toEntity())
    }

    override suspend fun upsertTopic(topic: Topic) {
        topicDao.upsertTopic(topic.toEntity())
    }

    override suspend fun deleteTopic(topic: Topic) {
        topicDao.deleteTopic(topic.toEntity())
    }

    override suspend fun getTotalAudioDuration(id: String): Long {
        val entry = getJournalEntryById(id)
        return entry?.let { fileManager.getTotalDuration(entry.path) } ?: 0L
    }
}