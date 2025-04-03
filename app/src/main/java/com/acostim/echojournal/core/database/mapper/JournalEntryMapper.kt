package com.acostim.echojournal.core.database.mapper

import com.acostim.echojournal.core.database.model.JournalEntryEntity
import com.acostim.echojournal.domain.model.Entry
import com.acostim.echojournal.presentation.model.Moods
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime

fun JournalEntryEntity.toModel() =
    Entry(
        id = id,
        filePath = filePath,
        title = title,
        description = description,
        mood = mood,
        topics = topics,
        date = Instant.fromEpochSeconds(date).toLocalDateTime(TimeZone.UTC),
        duration = duration,
        amplitudes = amplitudes.map { it.toFloat() }
    )

fun Entry.toEntity() = JournalEntryEntity(
    filePath = filePath,
    title = title,
    description = description,
    mood = mood ?: Moods.NEUTRAL.type,
    topics = topics,
    date = date.toInstant(TimeZone.UTC).epochSeconds,
    duration = duration,
    amplitudes = amplitudes.map { it.toInt() }
)
