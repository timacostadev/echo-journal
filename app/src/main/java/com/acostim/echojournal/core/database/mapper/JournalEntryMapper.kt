package com.acostim.echojournal.core.database.mapper

import com.acostim.echojournal.core.database.model.JournalEntryEntity
import com.acostim.echojournal.core.domain.JournalEntry
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime

fun JournalEntryEntity.toModel() =
    JournalEntry(
        id = id,
        path = path,
        title = title,
        description = description,
        mood = mood,
        topics = topics,
        createdAt = Instant.fromEpochSeconds(createdAt).toLocalDateTime(TimeZone.UTC),
        duration = duration,
        amplitudes = amplitudes
    )

fun JournalEntry.toEntity() =
    JournalEntryEntity(
        id = id,
        path = path,
        title = title,
        description = description,
        mood = mood,
        topics = topics,
        createdAt = createdAt.toInstant(TimeZone.UTC).epochSeconds,
        duration = duration,
        amplitudes = amplitudes,
    )
