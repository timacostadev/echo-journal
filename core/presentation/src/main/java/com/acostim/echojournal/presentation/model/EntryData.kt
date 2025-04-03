package com.acostim.echojournal.presentation.model

import com.acostim.echojournal.domain.model.Entry
import com.acostim.echojournal.domain.model.Topic
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

data class EntryData(
    val id: Int? = null,
    val mood: Mood? = null,
    val title: String = "",
    val description: String = "",
    val filePath: String = "",
    val elapsedTime: Long = 0L,
    val duration: Long = 0L,
    val date: LocalDateTime = Clock.System. now().toLocalDateTime(TimeZone. UTC),
    val topics: List<Topic> = emptyList(),
    val audioDuration: Int = 0,
    val audioProgress: Int = 0,
    val isPlaying: Boolean = false,
    val amplitudes: List<Float> = emptyList()
)

fun Entry.toUiModel(): EntryData {
    return EntryData(
        id = this.id,
        mood = this.mood?.toMood() ?: Moods.SAD,
        title = this.title,
        description = this.description,
        filePath = this.filePath,
        elapsedTime = this.elapsedTime,
        duration = this.duration,
        date = this.date,
        topics = this.topics,
        audioDuration = this.audioDuration,
        audioProgress = this.audioProgress,
        isPlaying = this.isPlaying,
        amplitudes = this.amplitudes
    )
}