package com.acostim.echojournal.core.domain

import java.util.UUID

data class MoodRecording(
    val id: String = UUID.randomUUID().toString(),
    val path: String,
    val title: String,
    val createdAt: Long,
    val duration: Long,
)
