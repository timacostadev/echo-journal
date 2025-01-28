package com.acostim.echojournal.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.acostim.echojournal.features.create.presentation.CreateRoute
import com.acostim.echojournal.features.home.navigation.navigateToCreate
import com.acostim.echojournal.features.home.presentation.HomeRoute
import kotlinx.serialization.Serializable

sealed interface Destinations {
    @Serializable
    data object Home : Destinations

    @Serializable
    data class Create(
        val recordingPath: String,
    ) : Destinations
}

@Composable
fun EchoJournalNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.Home,
        modifier = modifier,
    ) {
        composable<Destinations.Home> {
            HomeRoute(
                navigateToCreate = { recordingPath ->
                    navController.navigateToCreate(recordingPath)
                },
            )
        }

        composable<Destinations.Create> { backStackEntry ->
            CreateRoute(
                onNavigateUp = {
                    navController.navigateUp()
                },
            )
        }
    }
}
