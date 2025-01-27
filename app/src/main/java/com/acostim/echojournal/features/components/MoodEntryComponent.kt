package com.acostim.echojournal.features.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Neutral_Variant_90
import com.acostim.echojournal.ui.theme.Primary_90
import com.acostim.echojournal.utils.toHourFormat

@Composable
fun MoodEntryComponent(
    moodRecording: MoodRecording,
    showConnectingLineAbove: Boolean = true,
    showConnectingLineBelow: Boolean = true,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.Top,
    ) {
        // Ensure full width
        Column(
            modifier =
                Modifier
                    .width(48.dp)
                    .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (showConnectingLineAbove) {
                VerticalDivider(
                    color = Neutral_Variant_90,
                    modifier =
                        Modifier
                            .width(1.dp)
                            .height(16.dp),
                )
            } else {
                Spacer(Modifier.height(16.dp))
            }

            Image(
                painter = painterResource(R.drawable.mood_sad_active_on),
                contentDescription = "Timeline Icon",
                modifier = Modifier.size(24.dp),
            )

            if (showConnectingLineBelow) {
                VerticalDivider(
                    color = Neutral_Variant_90,
                    modifier =
                        Modifier
                            .width(1.dp)
                            .weight(1f),
                )
            }
        }

        Card(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
        ) {
            Column(Modifier.padding(16.dp)) {
                Row {
                    Text(
                        text = moodRecording.title,
                        style = MaterialTheme.typography.titleMedium,
                    )

                    Spacer(Modifier.weight(1f))

                    Text(moodRecording.createdAt.toHourFormat())
                }

                Spacer(Modifier.height(8.dp))

                AudioBar(
                    isPlaying = false,
                    progress = 0.5f,
                    elapsedTime = moodRecording.elapsedTime,
                    totalDuration = moodRecording.duration.toHourFormat(),
                    linearProgressColor =
                        LinearProgressColors(
                            color = Mood_Sad_35,
                            trackColor = Mood_Sad_80,
                            backgroundColor = Primary_90,
                            iconColor = Mood_Sad_35,
                        ),
                    onPlay = {},
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewMoodEntryCard() {
    MoodEntryComponent(
        moodRecording =
            MoodRecording(
                title = "montes",
                createdAt = 8428,
                elapsedTime = "0:00",
                duration = 8428,
            ),
    )
}
