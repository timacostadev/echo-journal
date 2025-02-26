package com.acostim.echojournal.features.create.presentation.model

import com.acostim.echojournal.core.domain.MoodRecording

data class PlayableMoodRecording(
    val moodRecording: MoodRecording,
    val elapsedTime: Long = 0L,
)
