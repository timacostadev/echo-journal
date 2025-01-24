package com.acostim.echojournal.features

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.features.components.AllMoodsFilterCard
import com.acostim.echojournal.features.components.EchoFilterChip
import com.acostim.echojournal.features.components.MoodEntryComponent
import com.acostim.echojournal.ui.theme.EchojournalTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    recordings: List<MoodRecording>,
    allMoodsFilterSelected: Boolean = false,
) {
    var selected by remember { mutableStateOf(false) }
    Column(
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            EchoFilterChip(
                selected = selected,
                label = "All Moods",
                onClick = {
                    selected = !selected
                },
                content = {
                    AllMoodsFilterCard()
                },
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp),
        ) {
            itemsIndexed(recordings) { index, moodRecording ->
                MoodEntryComponent(
                    modifier = Modifier,
                    moodRecording = moodRecording,
                    showConnectingLineAbove = index != 0,
                    showConnectingLineBelow = true, // Only show line for non-last items
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewTest() {
    EchojournalTheme {
        HomeScreen(
            modifier = Modifier.fillMaxSize(),
            recordings =
                listOf(
                    MoodRecording(
                        title = "My Entry",
                        creationTime = "17:30",
                        elapsedTime = "00:00",
                        totalDuration = "12:30",
                    ),
                    MoodRecording(
                        title = "My Entry",
                        creationTime = "17:30",
                        elapsedTime = "00:00",
                        totalDuration = "12:30",
                    ),
                ),
        )
    }
}
