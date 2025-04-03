package com.acostim.echojournal.presentation.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val PrimaryGradient = Brush.linearGradient(
    colors = listOf(Primary_60, Primary_40),
    start = Offset(0f, 0f),
    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
)

fun getLinearGradient(
    colors: List<Color>,
    alpha: Float = 1f,
    start: Offset = Offset.Zero,
    end: Offset = Offset.Infinite
): Brush {
    val modifiedAlphaColors = colors.map { originalColor -> originalColor.copy(alpha) }

    return Brush.linearGradient(
        colors = modifiedAlphaColors,
        start = start,
        end = end
    )
}