package com.acostim.echojournal.features.home.presentation.state

sealed interface HomeEvent {
    data class OnNavigateToCreateMood(val filePath: String): HomeEvent
}