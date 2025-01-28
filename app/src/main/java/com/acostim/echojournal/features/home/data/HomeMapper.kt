package com.acostim.echojournal.features.home.data

import com.acostim.echojournal.core.database.MoodRecordingEntity
import com.acostim.echojournal.core.domain.MoodRecording

fun MoodRecordingEntity.toMoodRecording() =
    MoodRecording(
        id = id,
        path = path,
        title = title,
        createdAt = createdAt,
        duration = duration,
    )

fun MoodRecording.toEntity() =
    MoodRecordingEntity(
        id = id,
        path = path,
        title = title,
        createdAt = createdAt,
        duration = duration,
    )
