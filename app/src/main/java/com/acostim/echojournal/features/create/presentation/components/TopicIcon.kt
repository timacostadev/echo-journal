package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.acostim.echojournal.presentation.theme.Neutral_Variant_80

@Composable
fun TopicIcon(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "#",
            style = MaterialTheme.typography.bodyLarge.copy(color = Neutral_Variant_80)
        )
    }
}