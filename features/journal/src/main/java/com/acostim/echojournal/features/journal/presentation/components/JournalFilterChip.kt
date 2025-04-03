package com.acostim.echojournal.features.journal.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.presentation.theme.Neutral_Variant_80
import com.acostim.echojournal.presentation.theme.Neutral_Variant_99
import com.acostim.echojournal.presentation.theme.Primary_30
import com.acostim.echojournal.presentation.theme.Secondary_95

@Composable
fun JournalFilterChip(
    selected: Boolean,
    label: @Composable () -> Unit,
    onClick: () -> Unit,
    content: @Composable () -> Unit,
) {
    Column {
        FilterChip(
            selected = selected,
            onClick = {
                onClick()
            },
            label = {
                label()
            },
            shape = RoundedCornerShape(16.dp),
            trailingIcon = {
                if (selected) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = null,
                    )
                }
            },
            border =
                BorderStroke(
                    width = 1.dp,
                    color = if (selected) Primary_30 else Neutral_Variant_80,
                ),
            colors =
                FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Neutral_Variant_99,
                    disabledLabelColor = Secondary_95,
                ),
        )

        if (selected) {
            content()
        }
    }
}
