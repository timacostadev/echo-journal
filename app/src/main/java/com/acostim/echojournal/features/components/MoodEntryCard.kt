package com.acostim.echojournal.features.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Primary_90

@Composable
private fun MoodEntryCard(moodRecording: MoodRecording) {
    Card(
        modifier =
            Modifier
                .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
    ) {
        Column(
            Modifier.padding(16.dp),
        ) {
            Row {
                Text(
                    text = moodRecording.title,
                    style = MaterialTheme.typography.titleMedium,
                )

                Spacer(Modifier.weight(1f))

                Text(moodRecording.creationTime)
            }

            Spacer(Modifier.height(8.dp))

            AudioBar(
                isPlaying = false,
                progress = 0.5f,
                currentTime = "00:00",
                totalDuration = "12:30",
            )
        }
    }
}

@Composable
private fun AudioBar(
    isPlaying: Boolean,
    progress: Float = 0.5f,
    currentTime: String,
    totalDuration: String,
    backgroundColor: Color = Primary_90,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier =
            Modifier
                .clip(RoundedCornerShape(28.dp))
                .background(backgroundColor)
                .padding(8.dp),
    ) {
        Surface(
            modifier = Modifier.clip(CircleShape),
            color = Color.White,
            shadowElevation = 10.dp,
        ) {
            IconButton(
                onClick = { },
                modifier = Modifier.size(48.dp),
            ) {
                androidx.compose.material3.Icon(
                    tint = Mood_Sad_35,
                    imageVector =
                        if (isPlaying) {
                            Icons.Default.Pause
                        } else {
                            Icons.Default.PlayArrow
                        },
                    contentDescription = if (isPlaying) "Pause" else "Play",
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
            color = Mood_Sad_35,
            trackColor = Mood_Sad_80,
        )

        Spacer(Modifier.width(4.dp))

        Text(
            text = "00:00/12:30",
            fontSize = 14.sp,
            textAlign = TextAlign.Start,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
