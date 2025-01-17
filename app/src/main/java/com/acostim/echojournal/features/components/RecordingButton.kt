package com.acostim.echojournal.features.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Primary_40
import com.acostim.echojournal.ui.theme.Primary_60
import com.acostim.echojournal.ui.theme.getLinearGradient

@Composable
fun RecordingButton(
    modifier: Modifier = Modifier,
    gradientColors: List<Color>,
) {

    val infiniteTransition = rememberInfiniteTransition()

    val outerCircleSize by infiniteTransition.animateFloat(
        initialValue = 100f,
        targetValue = 120f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    
    val innerCircleSize by infiniteTransition.animateFloat(
        initialValue = 80f,
        targetValue = 100f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    Box(
        contentAlignment = Alignment.Center
    ) {

        Box(
            Modifier
                .size(outerCircleSize.dp)
                .clip(CircleShape)
                .background(
                    getLinearGradient(
                        colors = gradientColors,
                        alpha = 0.5f
                    )
                )
        )

        Box(
            Modifier
                .size(innerCircleSize.dp)
                .clip(CircleShape)
                .background(
                    getLinearGradient(
                        colors = gradientColors,
                        alpha = 0.7f
                    )
                )
        )

        CircularActionButton(
            modifier = modifier.size(80.dp),
            brush = getLinearGradient(gradientColors),
            contentColor = Color.White,
            imageVector = Icons.Default.Mic,
            onClick = {

            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RecordingButtonPreview() {
    EchojournalTheme {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            RecordingButton(gradientColors = listOf(Primary_60, Primary_40))
        }
    }
}

