package com.acostim.echojournal.features.journal.navigation

import androidx.navigation.NavHostController
import com.acostim.echojournal.presentation.navigation.Destinations

fun NavHostController.navigateToCreate(recordingPath: String) {
    navigate(Destinations.Create(recordingPath))
}
