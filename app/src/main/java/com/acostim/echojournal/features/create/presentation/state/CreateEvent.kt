package com.acostim.echojournal.features.create.presentation.state

sealed interface CreateEvent {
    data object OnNavigateBack : CreateEvent
    data object OnNavigateToTopics : CreateEvent
}