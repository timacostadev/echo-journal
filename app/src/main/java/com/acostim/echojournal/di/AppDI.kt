package com.acostim.echojournal.di

import com.acostim.echojournal.App
import com.acostim.echojournal.data.AudioPlayer
import com.acostim.echojournal.data.AudioPlayerContract
import com.acostim.echojournal.data.AudioRecorder
import com.acostim.echojournal.data.AudioRecorderContract
import com.acostim.echojournal.features.HomeViewModel
import kotlinx.coroutines.CoroutineScope
import org.koin.android.ext.koin.androidApplication
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::HomeViewModel)
    factoryOf(::AudioRecorder) bind AudioRecorderContract::class
    factoryOf(::AudioPlayer) bind AudioPlayerContract::class
    single<CoroutineScope> {
        (androidApplication() as App).applicationScope
    }
}