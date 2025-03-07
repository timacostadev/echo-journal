package com.acostim.echojournal.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.acostim.echojournal.core.database.converter.IntListConverter
import com.acostim.echojournal.core.database.converter.TopicListConverter
import com.acostim.echojournal.core.database.dao.JournalEntryDao
import com.acostim.echojournal.core.database.dao.TopicDao
import com.acostim.echojournal.core.database.model.JournalEntryEntity
import com.acostim.echojournal.core.database.model.TopicEntity

@Database(entities = [JournalEntryEntity::class, TopicEntity::class], version = 1)
@TypeConverters(TopicListConverter::class, IntListConverter::class)
abstract class EchoJournalDatabase : RoomDatabase() {
    abstract val journalEntryDao: JournalEntryDao
    abstract val topicDao: TopicDao
}
