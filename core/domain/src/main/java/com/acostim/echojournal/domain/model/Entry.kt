package com.acostim.echojournal.domain.model

import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

data class Entry(
    val id: Int? = null,
    val mood: MoodType? = null,
    val title: String = "",
    val description: String = "",
    val filePath: String = "",
    val elapsedTime: Long = 0L,
    val duration: Long = 0L,
    val date: kotlinx.datetime.LocalDateTime = Clock.System.now().toLocalDateTime(TimeZone.UTC),
    val topics: List<Topic> = emptyList(),
    val audioDuration: Int = 0,
    val audioProgress: Int = 0,
    val isPlaying: Boolean = false,
    val amplitudes: List<Float> = emptyList(),
)