package com.acostim.echojournal.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acostim.echojournal.core.domain.MoodRecording
import com.acostim.echojournal.features.components.AllMoodsFilterCard
import com.acostim.echojournal.features.components.EchoFilterChip
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Primary_90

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
            Modifier.padding(16.dp),
        ) {
            items(recordings) { moodRecording ->
                MoodEntryCard(moodRecording)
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
                        "My Entry",
                        "17:30",
                    ),
                ),
        )
    }
}
