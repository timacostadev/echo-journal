package com.acostim.echojournal.features.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.ui.theme.Primary_40
import com.acostim.echojournal.ui.theme.Primary_60

@Composable
fun EchoFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape
    ) {
        Box(
            modifier = Modifier
                .defaultMinSize(
                    minWidth = 56.dp,
                    minHeight = 56.dp
                )
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Primary_60, Primary_40),
                        start = Offset(0f, 0f),
                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                tint = Color.White,
                imageVector = Icons.Default.Add,
                contentDescription = null
            )
        }
    }
}