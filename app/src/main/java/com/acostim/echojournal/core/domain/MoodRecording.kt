package com.acostim.echojournal.core.domain

data class MoodRecording(
    val title: String,
    val createdAt: Long,
    val elapsedTime: String,
    val duration: Long,
)
