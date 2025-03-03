package com.acostim.echojournal.core.domain

import kotlinx.datetime.LocalDateTime
import java.util.UUID

data class JournalEntry(
    val id: String = UUID.randomUUID().toString(),
    val path: String,
    val title: String,
    val description: String,
    val mood: MoodType,
    val topics: List<Topic>,
    val createdAt: LocalDateTime,
    val duration: Long,
    val amplitudes: List<Int>,
    val state: JournalState,
)
