package com.acostim.echojournal.core.data

import com.acostim.echojournal.core.database.dao.JournalEntryDao
import com.acostim.echojournal.core.database.dao.TopicDao
import com.acostim.echojournal.core.database.mapper.toEntity
import com.acostim.echojournal.core.database.mapper.toModel
import com.acostim.echojournal.core.database.model.JournalEntryEntity
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.presentation.viewmodel.Entry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import java.util.UUID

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

    override val journalEntries: Flow<List<Entry>> =
        journalEntryDao.getAllJournalEntries().map { moodRecordingEntities ->
            moodRecordingEntities.map {
                it.toModel()
            }
        }

    override suspend fun addEntry(entry: Entry) {
        journalEntryDao.upsertJournalEntry(entry.toEntity())
    }

    override suspend fun getEntryById(id: String): Entry? {
        return journalEntryDao.getJournalEntryById(id)?.toModel()
    }

    override suspend fun deleteEntry(entry: Entry) {
        fileManager.deleteAudioFile(entry.filePath)
        journalEntryDao.deleteJournalEntry(entry.toEntity())
    }

    override suspend fun addTopic(topic: Topic) {
        topicDao.upsertTopic(topic.toEntity())
    }

    override suspend fun deleteTopic(topic: Topic) {
        topicDao.deleteTopic(topic.toEntity())
    }
}