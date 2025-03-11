package com.acostim.echojournal.di

import androidx.room.Room
import com.acostim.echojournal.App
import com.acostim.echojournal.core.data.FileManagerImpl
import com.acostim.echojournal.core.data.JournalMediaPlayerImpl
import com.acostim.echojournal.core.data.JournalMediaRecorderImpl
import com.acostim.echojournal.core.data.JournalRepositoryImpl
import com.acostim.echojournal.core.data.RecordingTimerImpl
import com.acostim.echojournal.core.database.EchoJournalDatabase
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.JournalMediaPlayer
import com.acostim.echojournal.core.domain.JournalMediaRecorder
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.RecordingTimer
import com.acostim.echojournal.core.useCase.CreateAmplitudesFile
import com.acostim.echojournal.core.useCase.CreateFile
import com.acostim.echojournal.core.useCase.GetAmplitudes
import com.acostim.echojournal.core.useCase.GetJournalEntries
import com.acostim.echojournal.core.useCase.GetTopics
import com.acostim.echojournal.features.create.presentation.viewmodel.CreateViewModel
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
        factoryOf(::JournalMediaRecorderImpl) bind JournalMediaRecorder::class
        factoryOf(::JournalMediaPlayerImpl) bind JournalMediaPlayer::class
        singleOf(::JournalRepositoryImpl) bind JournalRepository::class
        factoryOf(::FileManagerImpl) bind FileManager::class
        factoryOf(::CreateFile)
        factoryOf(::CreateAmplitudesFile)
        factoryOf(::GetAmplitudes)
        factoryOf(::GetTopics)
        factoryOf(::GetJournalEntries)
        factoryOf(::RecordingTimerImpl) bind RecordingTimer::class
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

        single { get<EchoJournalDatabase>().journalEntryDao }
        single { get<EchoJournalDatabase>().topicDao }
    }
