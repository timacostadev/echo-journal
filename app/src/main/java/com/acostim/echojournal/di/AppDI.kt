package com.acostim.echojournal.di

import androidx.room.Room
import com.acostim.echojournal.App
import com.acostim.echojournal.core.data.AudioFileManager
import com.acostim.echojournal.core.data.AudioPlayer
import com.acostim.echojournal.core.data.AudioPlayerContract
import com.acostim.echojournal.core.data.AudioRecorder
import com.acostim.echojournal.core.data.AudioRecorderContract
import com.acostim.echojournal.core.data.JournalRepositoryImpl
import com.acostim.echojournal.core.database.EchoJournalDatabase
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.features.create.data.CreateRepository
import com.acostim.echojournal.features.create.presentation.CreateViewModel
import com.acostim.echojournal.features.home.data.HomeRepository
import com.acostim.echojournal.features.home.presentation.viewModel.HomeViewModel
import kotlinx.coroutines.CoroutineScope
import org.koin.android.ext.koin.androidApplication
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule =
    module {
        viewModelOf(::HomeViewModel)
        viewModelOf(::CreateViewModel)
        factoryOf(::AudioRecorder) bind AudioRecorderContract::class
        factoryOf(::AudioPlayer) bind AudioPlayerContract::class
        singleOf(::JournalRepositoryImpl) bind JournalRepository::class
        factoryOf(::AudioFileManager) bind FileManager::class
        single<CoroutineScope> {
            (androidApplication() as App).applicationScope
        }
        single {
            Room
                .databaseBuilder(
                    androidApplication(),
                    EchoJournalDatabase::class.java,
                    "echo_journal.db",
                ).fallbackToDestructiveMigration()
                .build()
        }

        single { get<EchoJournalDatabase>().moodRecordingDao }
        single { get<EchoJournalDatabase>().topicDao }
    }
