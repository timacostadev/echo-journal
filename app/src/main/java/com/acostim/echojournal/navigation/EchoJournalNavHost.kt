package com.acostim.echojournal.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navOptions
import androidx.navigation.toRoute
import com.acostim.echojournal.features.create.presentation.view.CreateRoute
import com.acostim.echojournal.features.journal.navigation.navigateToCreate
import com.acostim.echojournal.features.journal.presentation.view.HomeRoute
import com.acostim.echojournal.presentation.navigation.Destinations

@Composable
fun EchoJournalNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    isOpenedViaWidget: Boolean,
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.Home,
        modifier = modifier,
    ) {
        composable<Destinations.Home> {
            HomeRoute(
                isOpenedViaWidget = isOpenedViaWidget,
                navigateToCreate = { recordingPath ->
                    navController.navigateToCreate(recordingPath)
                },
            )
        }

        composable<Destinations.Create> { backStackEntry ->
            val route = backStackEntry.toRoute<Destinations.Create>()
            CreateRoute(
                filePath = route.recordingPath,
                onNavigateUp = {
                    navController.navigateUp()
                },
                onNavigateToTopics = {
                    navController.navigate(
                        route = Destinations.Home,
                        navOptions = navOptions {
                            popUpTo(Destinations.Home) {
                                inclusive = true
                            }
                        })
                },
            )
        }
    }
}
