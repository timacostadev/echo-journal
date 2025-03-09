package com.acostim.echojournal.features.home.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.JournalEntry
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.features.home.domain.PlayableJournalEntry
import com.acostim.echojournal.ui.components.AudioBar
import com.acostim.echojournal.ui.components.getAudioBarColor
import com.acostim.echojournal.ui.theme.Neutral_Variant_90
import com.acostim.echojournal.utils.formatToTime
import com.acostim.echojournal.utils.toFormattedDuration
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

@Composable
fun LazyItemScope.JournalEntryItem(
    modifier: Modifier = Modifier,
    isFirst: Boolean = false,
    isLast: Boolean = false,
    entry: PlayableJournalEntry,
    onPlayEntry: (PlayableJournalEntry) -> Unit,
    onPauseEntry: (PlayableJournalEntry) -> Unit,
) {

    val paddingHorizontal = with(LocalDensity.current) { 12.dp.toPx() }
    val paddingVertical = with(LocalDensity.current) { 32.dp.toPx() }

    Row(
        modifier = modifier
            .animateItem()
            .drawBehind {
                if (isFirst && isLast) return@drawBehind

                val x = paddingHorizontal

                val startY = if (isFirst) paddingVertical else 0
                val endY = if (isLast) paddingVertical else size.height

                drawLine(
                    color = Neutral_Variant_90,
                    strokeWidth = 2f,
                    start = Offset(x, startY.toFloat()),
                    end = Offset(x, endY),
                )
            },
        verticalAlignment = Alignment.Top,
    ) {

        Image(
            painter = getMoodImage(entry.entry.mood),
            contentDescription = "Mood Icon",
            modifier = Modifier
                .padding(top = 16.dp)
                .size(24.dp),
        )

        Spacer(Modifier.width(16.dp))


        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            colors = CardDefaults.cardColors().copy(
                containerColor = Color.White,
            ),
        ) {
            Column(Modifier.padding(16.dp)) {
                MoodEntryHeader(entry.entry)
                Spacer(Modifier.height(8.dp))

                AudioBar(
                    isPlaying = entry.isPlaying,
                    progress = (entry.elapsedTime.toFloat() / entry.entry.duration.toFloat()).coerceIn(
                        0f,
                        1f
                    ),
                    elapsedTime = entry.elapsedTime.toFormattedDuration(),
                    totalDuration = entry.entry.duration.toFormattedDuration(),
                    linearProgressColor = getAudioBarColor(entry.entry.mood),
                    amplitudes = listOf(),
                    onPlay = { onPlayEntry(entry) },
                    onPause = { onPauseEntry(entry) }
                )
            }
        }
    }
}

@Composable
private fun MoodEntryHeader(entry: JournalEntry) {
    Row {
        Text(
            text = entry.title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.weight(1f))
        Text(entry.createdAt.formatToTime(), color = MaterialTheme.colorScheme.onSurface)
    }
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
    LazyColumn(
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            JournalEntryItem(
                entry = PlayableJournalEntry(
                    isPlaying = true,
                    entry = JournalEntry(
                        path = "",
                        title = "Montes",
                        description = "Montes",
                        mood = MoodType.SAD,
                        topics = listOf(),
                        createdAt = Clock.System.now().toLocalDateTime(TimeZone.UTC),
                        duration = 8428,
                        amplitudes = listOf(0)
                    )
                ),
                onPlayEntry = {},
                onPauseEntry = {}
            )
        }
    }
}
