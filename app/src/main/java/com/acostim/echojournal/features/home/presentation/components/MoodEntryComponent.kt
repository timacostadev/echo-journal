package com.acostim.echojournal.features.home.presentation.components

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
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.ui.theme.Mood_Excited_35
import com.acostim.echojournal.ui.theme.Mood_Excited_80
import com.acostim.echojournal.ui.theme.Mood_Neutral_35
import com.acostim.echojournal.ui.theme.Mood_Neutral_80
import com.acostim.echojournal.ui.theme.Mood_Peaceful_35
import com.acostim.echojournal.ui.theme.Mood_Peaceful_80
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Mood_Stressed_35
import com.acostim.echojournal.ui.theme.Mood_Stressed_80
import com.acostim.echojournal.ui.theme.Neutral_Variant_90
import com.acostim.echojournal.ui.theme.Primary_90
import com.acostim.echojournal.utils.toFormattedDuration
import com.acostim.echojournal.utils.toHourFormat

@Composable
fun MoodEntryComponent(
    moodRecording: MoodRecording,
    elapsedPlayingTime: Long,
    onPlayRecording: (String) -> Unit,
    showConnectingLineAbove: Boolean = true,
    showConnectingLineBelow: Boolean = true,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().height(IntrinsicSize.Min),
        verticalAlignment = Alignment.Top,
    ) {
        MoodTimeline(showConnectingLineAbove, showConnectingLineBelow, moodRecording.mood)

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        ) {
            Column(Modifier.padding(16.dp)) {
                MoodEntryHeader(moodRecording)
                Spacer(Modifier.height(8.dp))
                MoodAudioBar(moodRecording, elapsedPlayingTime, onPlayRecording)
            }
        }
    }
}

@Composable
private fun MoodTimeline(
    showAbove: Boolean,
    showBelow: Boolean,
    moodType: MoodType
) {
    Column(
        modifier = Modifier.width(48.dp).fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (showAbove) ConnectingLine()
        Image(
            painter = getMoodImage(moodType),
            contentDescription = "Mood Icon",
            modifier = Modifier.size(24.dp),
        )
        if (showBelow) ConnectingLine(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ConnectingLine(modifier: Modifier = Modifier.height(16.dp)) {
    VerticalDivider(
        color = Neutral_Variant_90,
        modifier = modifier.width(1.dp),
    )
}

@Composable
private fun MoodEntryHeader(moodRecording: MoodRecording) {
    Row {
        Text(
            text = moodRecording.title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.weight(1f))
        Text(moodRecording.createdAt.toHourFormat(), color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun MoodAudioBar(
    moodRecording: MoodRecording,
    elapsedPlayingTime: Long,
    onPlayRecording: (String) -> Unit
) {
    AudioBar(
        isPlaying = true,
        progress = (elapsedPlayingTime.toFloat() / moodRecording.duration).coerceIn(0f, 1f),
        elapsedTime = elapsedPlayingTime.toFormattedDuration(),
        totalDuration = moodRecording.duration.toHourFormat(),
        linearProgressColor = getAudioBarColor(moodRecording.mood),
        onPlay = { onPlayRecording(moodRecording.path) },
    )
}

@Composable
private fun getMoodImage(moodType: MoodType) = when (moodType) {
    MoodType.STRESSED -> painterResource(R.drawable.mood_stressed_active_on)
    MoodType.SAD -> painterResource(R.drawable.mood_sad_active_on)
    MoodType.PEACEFUL -> painterResource(R.drawable.mood_peaceful_active_on)
    MoodType.NEUTRAL -> painterResource(R.drawable.mood_neutral_active_on)
    MoodType.EXCITED -> painterResource(R.drawable.mood_excited_active_on)
}

@Preview(showBackground = true)
@Composable
private fun PreviewMoodEntryCard() {
    MoodEntryComponent(
        moodRecording = MoodRecording(
            path = "",
            title = "Montes",
            description = "Montes",
            mood = MoodType.SAD,
            topics = listOf(),
            createdAt = 8428,
            duration = 8428,
        ),
        elapsedPlayingTime = 8428,
        onPlayRecording = {},
    )
}
