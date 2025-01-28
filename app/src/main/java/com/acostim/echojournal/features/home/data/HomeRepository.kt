package com.acostim.echojournal.features.home.data

import com.acostim.echojournal.core.data.AudioPlayer
import com.acostim.echojournal.core.data.AudioRecorder
import com.acostim.echojournal.core.database.MoodRecordingDao
import com.acostim.echojournal.core.domain.MoodRecording
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

class HomeRepository(
    private val audioRecorder: AudioRecorder,
    private val audioPlayer: AudioPlayer,
    private val moodRecordingDao: MoodRecordingDao,
    private val applicationScope: CoroutineScope,
) {
    fun getMoodRecordings(): Flow<List<MoodRecording>> =
        moodRecordingDao.getMoodRecordings().map { moodRecordingEntities ->
            moodRecordingEntities.map {
                it.toMoodRecording()
            }
        }

    fun getElapsedRecordingTime(): StateFlow<String> = audioRecorder.elapsedTimeFlow

    fun getElapsedPlayingTime(): StateFlow<Long> = audioPlayer.elapsedTimeFlow

    fun startMoodRecording() {
        audioRecorder.start()
    }

    fun resumeMoodRecording() {
        audioRecorder.resume()
    }

    fun pauseMoodRecording() {
        audioRecorder.pause()
    }

    fun stopMoodRecording() {
        audioRecorder.stop()
    }

    suspend fun play(path: String) {
        val recording = moodRecordingDao.getMoodRecordingByPath(path)
        recording?.let {
            audioPlayer.play(it.path)
        }
    }
}
