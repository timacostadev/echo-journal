package com.acostim.echojournal.core.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [AudioEntity::class], version = 1)
abstract class EchoJournalDatabase : RoomDatabase() {
    abstract val audioDao: AudioDao
}
