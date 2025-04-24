package com.acostim.echojournal

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.acostim.echojournal.navigation.EchoJournalNavHost

@Composable
fun EchoJournalApp(
    modifier: Modifier = Modifier,
    isOpenedViaWidget: Boolean,
    navController: NavHostController = rememberNavController()
) {
    EchoJournalNavHost(
        navController = navController,
        modifier = modifier,
        isOpenedViaWidget = isOpenedViaWidget
    )
}