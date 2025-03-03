package com.acostim.echojournal.features.home.domain

import com.acostim.echojournal.core.domain.JournalE
import kotlinx.datetime.LocalDate

sealed interface MoodRecordingListEntry

data class PlayableMoodRecording(
    val recording: JournalE,
    val isPlaying: Boolean = false,
    val elapsedTime: Long = 0L,
) : MoodRecordingListEntry

sealed interface MoodRecordingHeader : MoodRecordingListEntry {
    data object Today : MoodRecordingHeader
    data object Yesterday : MoodRecordingHeader
    data class OnDate(val date: LocalDate) : MoodRecordingHeader
}