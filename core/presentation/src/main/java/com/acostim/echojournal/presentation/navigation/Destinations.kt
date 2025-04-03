package com.acostim.echojournal.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface Destinations {
    @Serializable
    data object Home : Destinations

    @Serializable
    data class Create(
        val recordingPath: String,
    ) : Destinations
}