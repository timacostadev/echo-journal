package com.acostim.echojournal.presentation.components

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acostim.echojournal.presentation.model.EntryData
import com.acostim.echojournal.presentation.model.Moods
import com.acostim.echojournal.core.presentation.R

@Composable
fun AudioBar(
    entry: EntryData,
    isPlaying: Boolean,
    progress: Float = 0.5f,
    elapsedTime: String,
    totalDuration: String,
    amplitudes: List<Float>,
    onPlay: () -> Unit,
    onPause: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier =
            Modifier
                .clip(RoundedCornerShape(28.dp))
                .background(entry.mood?.color?.copy(alpha = 0.1f) ?: Moods.SAD.color.copy(alpha = 0.1f))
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
                    } else {
                        onPlay()
                    }
                },
                modifier = Modifier.size(24.dp),
            ) {
                Icon(
                    tint = entry.mood?.color ?: Moods.SAD.color,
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

        AmplitudesBar(
            modifier = Modifier
                .weight(1f)
                .height(32.dp)
                .padding(horizontal = 6.dp),
            progress = toAudioWaveFormValue(audioProgress = progress, audioDuration = entry.duration.toFloat()),
            spikeWidth = 6.dp,
            spikePadding = 2.dp,
            spikeRadius = 10.dp,
            waveformBrush = SolidColor(entry.mood?.color?.copy(alpha = 0.2f) ?: Moods.SAD.color.copy(alpha = 0.2f)),
            progressBrush = SolidColor(entry.mood?.color ?: Moods.SAD.color),
            amplitudes = amplitudes.map { it.toInt() },
            onProgressChange = { newValue ->

            },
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

private fun toAudioWaveFormValue(audioProgress: Float, audioDuration: Float): Float {
    val value = (audioProgress / audioDuration).coerceIn(0f, 1f)
    return value
}

@Preview(showBackground = true)
@Composable
private fun AudioBarPreview() {
    Surface {
        AudioBar(
            entry = EntryData(
                mood = Moods.SAD
            ),
            isPlaying = true,
            progress = 0.5f,
            elapsedTime = "00:00",
            totalDuration = "12:30",
            onPlay = {},
            onPause = {},
            amplitudes = listOf(70000f, 23423f, 234234f, 2f, 3f, 4f)
        )
    }
}
