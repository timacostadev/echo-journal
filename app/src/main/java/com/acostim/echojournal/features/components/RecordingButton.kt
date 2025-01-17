package com.acostim.echojournal.features.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Mic
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.ui.theme.getLinearGradient


sealed interface RecordingState {
    data object Idle : RecordingState
    data object Recording : RecordingState
    data object Paused : RecordingState
}

@Composable
fun RecordingButton(
    modifier: Modifier = Modifier,
    gradientColors: List<Color>,
    state: RecordingState = RecordingState.Idle,
    onRecording: () -> Unit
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
        contentAlignment = Alignment.Center,
        modifier = modifier.size(120.dp)
    ) {

        if (state == RecordingState.Recording) {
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
        }


        CircularActionButton(
            modifier = modifier.size(80.dp),
            brush = getLinearGradient(gradientColors),
            contentColor = Color.White,
            imageVector = if (state == RecordingState.Recording) Icons.Default.Check else Icons.Default.Mic,
            onClick = onRecording
        )
    }
}

//@Preview(showBackground = true)
//@Composable
//fun RecordingButtonPreview() {
//    EchojournalTheme {
//        Column(
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center,
//            modifier = Modifier.fillMaxSize()
//        ) {
//            RecordingButton(
//                gradientColors = listOf(Primary_60, Primary_40),
//                stopRecording = {},
//                startRecording = {},
//            )
//        }
//    }
//}

