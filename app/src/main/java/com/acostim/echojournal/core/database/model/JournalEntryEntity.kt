package com.acostim.echojournal.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.acostim.echojournal.domain.model.MoodType
import com.acostim.echojournal.domain.model.Topic

@Entity(tableName = "journal_entry")
data class JournalEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val filePath: String,
    val title: String,
    val description: String,
    val mood: MoodType,
    val topics: List<Topic>,
    val duration: Long,
    val amplitudes: List<Int>,
    val date: Long,
)