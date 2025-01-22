package com.acostim.echojournal.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audio")
data class AudioEntity(
    @PrimaryKey val path: String,
    val addedTimestamp: Long,
)
