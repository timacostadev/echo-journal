package com.acostim.echojournal.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.acostim.echojournal.core.domain.JournalState
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.Topic

@Entity(tableName = "journal_entry")
data class JournalEntryEntity(
    @PrimaryKey val id: String,
    val path: String,
    val title: String,
    val description: String,
    val mood: MoodType,
    val topics: List<Topic>,
    val duration: Long,
    val createdAt: Long,
    val state: JournalState
)