package com.acostim.echojournal.core.data

import android.util.Log
import com.acostim.echojournal.core.database.AudioDao
import com.acostim.echojournal.core.database.toDomain
import com.acostim.echojournal.core.domain.MoodRecording
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class AudioRepository(
    private val audioRecorder: AudioRecorder,
    private val audioPlayer: AudioPlayer,
    private val audioDao: AudioDao,
    private val applicationScope: CoroutineScope,
) {
    fun getMoodRecordings(): Flow<List<MoodRecording>> =
        audioDao.getMoodRecordings().map { moodRecordingEntities ->
            moodRecordingEntities.map {
                it.toDomain()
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
        audioRecorder.stop {
            applicationScope.launch {
                Log.d("TIMM", "saving record")
                audioDao.upsertMoodRecording(it)
            }
        }
    }

    suspend fun play(path: String) {
        val recording = audioDao.getMoodRecordingByPath(path)
        recording?.let {
            audioPlayer.play(it.path)
        }
    }
}
