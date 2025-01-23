package com.acostim.echojournal.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mood_recording")
data class MoodRecordingEntity(
    @PrimaryKey val path: String,
    val title: String,
    val duration: String,
    val addedTimestamp: Long,
)
