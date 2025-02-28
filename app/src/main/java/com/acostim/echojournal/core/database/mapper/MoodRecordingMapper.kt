package com.acostim.echojournal.core.database.mapper

import androidx.compose.material3.TimeInput
import com.acostim.echojournal.core.database.model.MoodRecordingEntity
import com.acostim.echojournal.core.domain.MoodRecording
import kotlinx.datetime.Instant
import kotlinx.datetime.Instant.Companion
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime

fun MoodRecordingEntity.toMoodRecording() =
    MoodRecording(
        id = id,
        path = path,
        title = title,
        description = description,
        mood = mood,
        topics = topics,
        createdAt = Instant.fromEpochSeconds(createdAt).toLocalDateTime(TimeZone.UTC),
        duration = duration,
    )

fun MoodRecording.toEntity() =
    MoodRecordingEntity(
        id = id,
        path = path,
        title = title,
        description = description,
        mood = mood,
        topics = topics,
        createdAt = createdAt.toInstant(TimeZone.UTC).epochSeconds,
        duration = duration,
    )
