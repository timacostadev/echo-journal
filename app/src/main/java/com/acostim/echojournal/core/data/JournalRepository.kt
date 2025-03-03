package com.acostim.echojournal.core.data

import com.acostim.echojournal.core.database.dao.MoodRecordingDao
import com.acostim.echojournal.core.database.dao.TopicDao
import com.acostim.echojournal.core.database.mapper.toEntity
import com.acostim.echojournal.core.database.mapper.toMoodRecording
import com.acostim.echojournal.core.database.mapper.toTopic
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.core.domain.Topic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class JournalRepositoryImpl(
    private val fileManager: FileManager,
    private val moodDao: MoodRecordingDao,
    private val topicDao: TopicDao,
): JournalRepository {

    override val topics: Flow<List<Topic>> = topicDao.getTopics().map { entities ->
        entities.map {
            it.toTopic()
        }
    }

    override val moodRecordings: Flow<List<MoodRecording>> =
        moodDao.getMoodRecordings().map { moodRecordingEntities ->
            moodRecordingEntities.map {
                it.toMoodRecording()
            }
        }

    override suspend fun upsertMoodRecordings(moodRecording: MoodRecording) {
        moodDao.upsertMoodRecording(moodRecording.toEntity())
    }

    override suspend fun upsertTopic(topic: Topic) {
        topicDao.upsertTopic(topic.toEntity())
    }

    override suspend fun deleteTopic(topic: Topic) {
        topicDao.deleteTopic(topic.toEntity())
    }

    override fun deleteAudioFile(path: String): Boolean {
        return fileManager.deleteAudioFile(path)
    }

    override fun getTotalAudioDuration(path: String): Long {
        return fileManager.getTotalDuration(path)
    }
}