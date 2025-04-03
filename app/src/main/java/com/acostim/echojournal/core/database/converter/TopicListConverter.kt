package com.acostim.echojournal.core.database.converter

import androidx.room.TypeConverter
import com.acostim.echojournal.domain.model.Topic
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class TopicListConverter  {
    private val gson = Gson()

    @TypeConverter
    fun fromTopicList(topics: List<Topic>): String {
        return gson.toJson(topics)
    }

    @TypeConverter
    fun toTopicList(data: String): List<Topic> {
        val listType = object : TypeToken<List<Topic>>() {}.type
        return gson.fromJson(data, listType) ?: emptyList()
    }
}
