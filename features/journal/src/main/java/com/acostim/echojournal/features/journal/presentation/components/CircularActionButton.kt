package com.acostim.echojournal.features.journal.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun CircularActionButton(
    onClick: () -> Unit,
    brush: Brush,
    contentColor: Color,
    imageVector: ImageVector,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape,
    ) {
        Box(
            modifier =
                Modifier
                    .defaultMinSize(
                        minWidth = 54.dp,
                        minHeight = 54.dp,
                    ).background(
                        brush = brush,
                    ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                tint = contentColor,
                imageVector = imageVector,
                contentDescription = null,
            )
        }
    }
}

@Composable
fun CircularActionButton(
    onClick: () -> Unit,
    containerColor: Color,
    contentColor: Color,
    imageVector: ImageVector,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape,
    ) {
        Box(
            modifier =
                Modifier
                    .defaultMinSize(
                        minWidth = 56.dp,
                        minHeight = 56.dp,
                    ).background(containerColor),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                tint = contentColor,
                imageVector = imageVector,
                contentDescription = null,
            )
        }
    }
}
