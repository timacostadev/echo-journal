package com.acostim.echojournal.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import com.acostim.echojournal.ui.theme.Neutral_Variant_99
import com.acostim.echojournal.ui.theme.Secondary_95

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EchoTopbar(
    colors: TopAppBarColors =
        TopAppBarDefaults.topAppBarColors(
            containerColor = Neutral_Variant_99,
        ),
    title: @Composable () -> Unit,
    isBackButtonEnabled: Boolean = false,
    onNavigateUp: (() -> Unit)? = null,
) {
    TopAppBar(
        colors = colors,
        title = title,
        navigationIcon = {
            if (isBackButtonEnabled) {
                IconButton(
                    onClick = {
                        onNavigateUp?.invoke()
                    },
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                }
            }
        },
    )
}
