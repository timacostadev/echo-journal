package com.acostim.echojournal.core.database

import com.acostim.echojournal.core.domain.MoodRecording

fun MoodRecordingEntity.toMoodRecording() =
    MoodRecording(
        id = id,
        path = path,
        title = title,
        description = description,
        mood = mood,
        topics = topics,
        createdAt = createdAt,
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
        createdAt = createdAt,
        duration = duration,
    )
