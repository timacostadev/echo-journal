package com.acostim.echojournal.features.create.presentation.model

import com.acostim.echojournal.core.domain.MoodRecording

data class PlayableMoodRecording(
    val recording: MoodRecording,
    val isPlaying: Boolean = false,
    val elapsedTime: Long = 0L,
)
