package com.acostim.echojournal.features.home.navigation

import androidx.navigation.NavHostController
import com.acostim.echojournal.navigation.Destinations

fun NavHostController.navigateToCreate(recordingPath: String) {
    navigate(Destinations.Create(recordingPath))
}
