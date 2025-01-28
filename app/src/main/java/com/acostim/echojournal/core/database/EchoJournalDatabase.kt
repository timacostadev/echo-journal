package com.acostim.echojournal.core.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [MoodRecordingEntity::class], version = 1)
abstract class EchoJournalDatabase : RoomDatabase() {
    abstract val moodRecordingDao: MoodRecordingDao
}
