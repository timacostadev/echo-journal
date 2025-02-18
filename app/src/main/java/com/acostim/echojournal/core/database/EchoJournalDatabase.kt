package com.acostim.echojournal.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.acostim.echojournal.core.database.converter.TopicListConverter
import com.acostim.echojournal.core.database.dao.MoodRecordingDao
import com.acostim.echojournal.core.database.dao.TopicDao
import com.acostim.echojournal.core.database.model.MoodRecordingEntity
import com.acostim.echojournal.core.database.model.TopicEntity

@Database(entities = [MoodRecordingEntity::class, TopicEntity::class], version = 1)
@TypeConverters(TopicListConverter::class)
abstract class EchoJournalDatabase : RoomDatabase() {
    abstract val moodRecordingDao: MoodRecordingDao
    abstract val topicDao: TopicDao
}
