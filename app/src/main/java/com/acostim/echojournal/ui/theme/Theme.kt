package com.acostim.echojournal.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val colorScheme = lightColorScheme(
    surface = Primary_100,
    surfaceVariant = Neutral_Variant_90,
    inverseOnSurface = Secondary_95,
    onSurface = Neutral_Variant_10,
    onSurfaceVariant = Neutral_Variant_30,
    outline = Neutral_Variant_50,
    outlineVariant = Neutral_Variant_80,
    primary = Primary_30,
    primaryContainer = Primary_50,
    onPrimary = Primary_100,
    inversePrimary = Secondary_80,
    secondary = Secondary_30,
    secondaryContainer = Secondary_50,
    surfaceTint = Color(0xFF475D92),
    background = Neutral_Variant_99,
    onError = Error_100,
    onErrorContainer = Error_20,
    errorContainer = Error_95,
)

@Composable
fun EchojournalTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}