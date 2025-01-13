package com.acostim.echojournal.features

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.features.components.AllMoodsFilterCard
import com.acostim.echojournal.features.components.EchoFilterChip
import com.acostim.echojournal.ui.theme.Neutral_Variant_80
import com.acostim.echojournal.ui.theme.Neutral_Variant_99
import com.acostim.echojournal.ui.theme.Primary_30
import com.acostim.echojournal.ui.theme.Secondary_95

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    recordings: List<Recording>,
    allMoodsFilterSelected: Boolean = false,
) {
    var selected by remember { mutableStateOf(false) }
    Box(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            EchoFilterChip(
                selected = selected,
                label = "All Moods",
                onClick = {
                    selected = !selected
                },
                content = {
                    AllMoodsFilterCard()
                }
            )
        }

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

        }
    }
}