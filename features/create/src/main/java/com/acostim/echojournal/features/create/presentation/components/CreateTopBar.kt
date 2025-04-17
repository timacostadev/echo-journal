package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.acostim.echojournal.core.presentation.R
import com.acostim.echojournal.presentation.components.EchoTopbar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTopBar(onNavigateUp: () -> Unit) {
    EchoTopbar(
        title = {
            Text(
                text = stringResource(R.string.my_entry),
                fontWeight = FontWeight.Bold,
            )
        },
        isBackButtonEnabled = true,
        onNavigateUp = onNavigateUp,
    )
}
