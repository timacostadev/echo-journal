package com.acostim.echojournal.features.home.presentation

sealed interface HomeEvent {
    data class OnNavigateToCreateMood(val filePath: String): HomeEvent
}