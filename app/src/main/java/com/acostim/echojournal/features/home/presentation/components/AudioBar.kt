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
import androidx.compose.material3.Icon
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
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.ui.theme.Mood_Excited_35
import com.acostim.echojournal.ui.theme.Mood_Excited_80
import com.acostim.echojournal.ui.theme.Mood_Excited_95
import com.acostim.echojournal.ui.theme.Mood_Neutral_35
import com.acostim.echojournal.ui.theme.Mood_Neutral_80
import com.acostim.echojournal.ui.theme.Mood_Neutral_95
import com.acostim.echojournal.ui.theme.Mood_Peaceful_35
import com.acostim.echojournal.ui.theme.Mood_Peaceful_80
import com.acostim.echojournal.ui.theme.Mood_Peaceful_95
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Mood_Sad_95
import com.acostim.echojournal.ui.theme.Mood_Stressed_35
import com.acostim.echojournal.ui.theme.Mood_Stressed_80
import com.acostim.echojournal.ui.theme.Mood_Stressed_95
import com.acostim.echojournal.ui.theme.Primary_90

@Composable
fun AudioBar(
    progress: Float = 0.5f,
    elapsedTime: String,
    totalDuration: String,
    linearProgressColor: LinearProgressColors,
    onPlay: () -> Unit,
    onPause: () -> Unit,
) {
    var isPlaying by remember { mutableStateOf(false) }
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
                    if (isPlaying) {
                        onPause()
                        isPlaying = false
                    } else {
                        onPlay()
                        isPlaying = true
                    }
                },
                modifier = Modifier.size(24.dp),
            ) {
                Icon(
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

@Composable
fun getAudioBarColor(type: MoodType?): LinearProgressColors {
    return when (type) {
        MoodType.EXCITED -> {
            LinearProgressColors(
                color = Mood_Excited_35,
                trackColor = Mood_Excited_80,
                backgroundColor = Mood_Excited_95,
                iconColor = Mood_Excited_35,
            )
        }

        MoodType.PEACEFUL -> {
            LinearProgressColors(
                color = Mood_Peaceful_35,
                trackColor = Mood_Peaceful_80,
                backgroundColor = Mood_Peaceful_95,
                iconColor = Mood_Peaceful_35,
            )
        }

        MoodType.NEUTRAL -> {
            LinearProgressColors(
                color = Mood_Neutral_35,
                trackColor = Mood_Neutral_80,
                backgroundColor = Mood_Neutral_95,
                iconColor = Mood_Neutral_35,
            )
        }

        MoodType.SAD -> {
            LinearProgressColors(
                color = Mood_Sad_35,
                trackColor = Mood_Sad_80,
                backgroundColor = Mood_Sad_95,
                iconColor = Mood_Sad_35,
            )
        }

        MoodType.STRESSED -> {
            LinearProgressColors(
                color = Mood_Stressed_35,
                trackColor = Mood_Stressed_80,
                backgroundColor = Mood_Stressed_95,
                iconColor = Mood_Stressed_35,
            )
        }

        null -> {
            LinearProgressColors(
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.inversePrimary,
                backgroundColor = MaterialTheme.colorScheme.inverseOnSurface,
                iconColor = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AudioBarPreview() {
    AudioBar(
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
        onPlay = {},
        onPause = {}
    )
}
