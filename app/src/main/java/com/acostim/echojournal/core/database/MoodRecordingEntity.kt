package com.acostim.echojournal.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.acostim.echojournal.core.domain.MoodRecording

@Entity(tableName = "mood_recording")
data class MoodRecordingEntity(
    @PrimaryKey val path: String,
    val title: String,
    val duration: Long,
    val createdAt: Long,
)

fun MoodRecordingEntity.toDomain() =
    MoodRecording(
        path = path,
        title = title,
        createdAt = createdAt,
        duration = duration,
    )
