package com.acostim.echojournal.core.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface AudioDao {
    @Query("SELECT * FROM audio")
    fun getAudios(): Flow<AudioEntity>

    @Upsert
    fun upsertAudio(audio: AudioEntity)
}
