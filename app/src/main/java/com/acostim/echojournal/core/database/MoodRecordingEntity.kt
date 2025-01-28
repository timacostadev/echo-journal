package com.acostim.echojournal.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mood_recording")
data class MoodRecordingEntity(
    @PrimaryKey val id: String,
    val path: String,
    val title: String,
    val duration: Long,
    val createdAt: Long,
)
