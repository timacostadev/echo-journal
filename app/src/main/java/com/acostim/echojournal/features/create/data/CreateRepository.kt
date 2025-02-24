package com.acostim.echojournal.features.create.data

import com.acostim.echojournal.core.data.AudioPlayer
import com.acostim.echojournal.core.database.dao.MoodRecordingDao
import com.acostim.echojournal.core.database.dao.TopicDao
import com.acostim.echojournal.core.database.mapper.toEntity
import com.acostim.echojournal.core.database.mapper.toTopic
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.core.domain.Topic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CreateRepository(
    private val fileManager: FileManager,
    private val audioPlayer: AudioPlayer,
    private val moodDao: MoodRecordingDao,
    private val topicDao: TopicDao,
) {

    val elapsedTime = audioPlayer.elapsedTimeFlow

    suspend fun upsertMoodRecordings(moodRecording: MoodRecording) {
        moodDao.upsertMoodRecording(moodRecording.toEntity())
    }

    val topics: Flow<List<Topic>> = topicDao.getTopics().map { entities ->
        entities.map {
            it.toTopic()
        }
    }

    suspend fun upsertTopic(topic: Topic) {
        topicDao.upsertTopic(topic.toEntity())
    }

    suspend fun deleteTopic(topic: Topic) {
        topicDao.deleteTopic(topic.toEntity())
    }

    fun deleteAudioFile(path: String): Boolean {
        return fileManager.deleteAudioFile(path)
    }

    fun getTotalAudioDuration(path: String): Long {
        return fileManager.getTotalDuration(path)
    }

    fun playAudio(path: String, onComplete: () -> Unit) {
        audioPlayer.play(path, onComplete)
    }

    fun pauseAudio() {
        audioPlayer.pause()
    }
}
