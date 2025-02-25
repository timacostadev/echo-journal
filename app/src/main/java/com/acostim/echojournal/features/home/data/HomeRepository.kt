package com.acostim.echojournal.features.home.data

import com.acostim.echojournal.core.data.AudioPlayer
import com.acostim.echojournal.core.data.AudioRecorder
import com.acostim.echojournal.core.database.dao.MoodRecordingDao
import com.acostim.echojournal.core.database.dao.TopicDao
import com.acostim.echojournal.core.database.mapper.toMoodRecording
import com.acostim.echojournal.core.database.mapper.toTopic
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.core.domain.Topic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HomeRepository(
    private val audioRecorder: AudioRecorder,
    private val audioPlayer: AudioPlayer,
    private val moodDao: MoodRecordingDao,
    private val topicDao: TopicDao,
) {
    val elapsedRecordingTime = audioRecorder.elapsedTimeFlow

    fun getAllTopics(): Flow<List<Topic>> =
        topicDao.getTopics().map { topicEntities ->
            topicEntities.map {
                it.toTopic()
            }
        }

    fun getMoodRecordings(): Flow<List<MoodRecording>> =
        moodDao.getMoodRecordings().map { moodRecordingEntities ->
            moodRecordingEntities.map {
                it.toMoodRecording()
            }
        }

    fun startMoodRecording() {
        audioRecorder.start()
    }

    fun resumeMoodRecording() {
        audioRecorder.resume()
    }

    fun pauseMoodRecording() {
        audioRecorder.pause()
    }

    fun stopMoodRecording(): String? {
        return audioRecorder.stop()
    }


    suspend fun play(path: String) {
        val recording = moodDao.getMoodRecordingByPath(path)
        recording?.let {
            //audioPlayer.play(it.path)
        }
    }
}
