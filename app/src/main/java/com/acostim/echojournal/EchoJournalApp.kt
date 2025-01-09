package com.acostim.echojournal

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.acostim.echojournal.navigation.EchoJournalNavHost

@Composable
fun EchoJournalApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    EchoJournalNavHost(
        navController = navController,
        modifier = modifier
    )
}