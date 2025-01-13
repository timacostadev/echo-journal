package com.acostim.echojournal.features.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.acostim.echojournal.R
import com.acostim.echojournal.ui.theme.Secondary_95

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EchoTopbar() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Secondary_95
        ),
        title = {
            Text(
                text = stringResource(R.string.tpbar_title),
                fontWeight = FontWeight.Bold
            )
        }
    )
}