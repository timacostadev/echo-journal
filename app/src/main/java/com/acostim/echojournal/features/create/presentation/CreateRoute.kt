package com.acostim.echojournal.features.create.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.acostim.echojournal.features.create.presentation.components.CreateTopBar

@Composable
fun CreateRoute(onNavigateUp: () -> Unit) {
    Scaffold(
        topBar = {
            CreateTopBar(
                onNavigateUp = onNavigateUp,
            )
        },
    ) { innerPadding ->
        CreateScreen(Modifier.padding(innerPadding))
    }
}

@Composable
fun CreateScreen(modifier: Modifier = Modifier) {
    Column {
    }
}
