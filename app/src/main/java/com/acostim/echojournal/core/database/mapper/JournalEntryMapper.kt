package com.acostim.echojournal.core.database.mapper

import com.acostim.echojournal.core.database.model.JournalEntryEntity
import com.acostim.echojournal.features.create.presentation.model.Moods
import com.acostim.echojournal.features.create.presentation.viewmodel.Entry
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
        mood = Moods.allMoods.find { it.type == mood } ?: Moods.NEUTRAL,
        topics = topics,
        date = Instant.fromEpochSeconds(date).toLocalDateTime(TimeZone.UTC),
        duration = duration,
        amplitudes = amplitudes.map { it.toFloat() }
    )

fun Entry.toEntity() = JournalEntryEntity(
    filePath = filePath,
    title = title,
    description = description,
    mood = mood?.type ?: Moods.NEUTRAL.type,
    topics = topics,
    date = date.toInstant(TimeZone.UTC).epochSeconds,
    duration = duration,
    amplitudes = amplitudes.map { it.toInt() }
)
