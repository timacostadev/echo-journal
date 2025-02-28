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
    val elapsedTime = audioPlayer.elapsedTimeFlow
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


    fun playAudio(path: String, onComplete: () -> Unit) {
        audioPlayer.play(path, onComplete)
    }

    fun pauseAudio() {
        audioPlayer.pause()
    }
}
