package com.acostim.echojournal.core.domain

data class MoodRecording(
    val path: String,
    val title: String,
    val createdAt: Long,
    val duration: Long,
)
