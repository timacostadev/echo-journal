package com.acostim.echojournal.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.Topic
import java.time.LocalDate

@Entity(tableName = "mood_recording")
data class MoodRecordingEntity(
    @PrimaryKey val id: String,
    val path: String,
    val title: String,
    val description: String,
    val mood: MoodType,
    val topics: List<Topic>,
    val duration: Long,
    val createdAt: Long,
)
