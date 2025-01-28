package com.acostim.echojournal.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acostim.echojournal.R
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Primary_90

@Composable
fun AudioBar(
    isPlaying: Boolean,
    progress: Float = 0.5f,
    elapsedTime: String,
    totalDuration: String,
    linearProgressColor: LinearProgressColors,
    onPlay: (Boolean) -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier =
            Modifier
                .clip(RoundedCornerShape(28.dp))
                .background(linearProgressColor.backgroundColor)
                .padding(8.dp),
    ) {
        Surface(
            modifier = Modifier.clip(CircleShape),
            color = Color.White,
            shadowElevation = 10.dp,
        ) {
            IconButton(
                onClick = {
                    onPlay(isPlaying)
                },
                modifier = Modifier.size(24.dp),
            ) {
                androidx.compose.material3.Icon(
                    tint = linearProgressColor.iconColor,
                    imageVector =
                        if (isPlaying) {
                            Icons.Default.Pause
                        } else {
                            Icons.Default.PlayArrow
                        },
                    contentDescription =
                        stringResource(
                            if (isPlaying) {
                                R.string.pause
                            } else {
                                R.string.play
                            },
                        ),
                )
            }
        }

        Spacer(Modifier.width(8.dp))

        LinearProgressIndicator(
            progress = { progress },
            modifier =
                Modifier
                    .height(4.dp)
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp)),
            color = linearProgressColor.color,
            trackColor = linearProgressColor.trackColor,
        )

        Spacer(Modifier.width(8.dp))

        Text(
            text = "$elapsedTime/$totalDuration",
            fontSize = 14.sp,
            textAlign = TextAlign.Start,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

data class LinearProgressColors(
    val color: Color,
    val trackColor: Color,
    val backgroundColor: Color,
    val iconColor: Color = color,
)

@Preview(showBackground = true)
@Composable
private fun AudioBarPreview() {
    var isPlaying by remember { mutableStateOf(false) }
    AudioBar(
        isPlaying = isPlaying,
        progress = 0.5f,
        elapsedTime = "00:00",
        totalDuration = "12:30",
        linearProgressColor =
            LinearProgressColors(
                color = Mood_Sad_35,
                trackColor = Mood_Sad_80,
                backgroundColor = Primary_90,
                iconColor = Mood_Sad_35,
            ),
        onPlay = {
            isPlaying = !isPlaying
        },
    )
}
