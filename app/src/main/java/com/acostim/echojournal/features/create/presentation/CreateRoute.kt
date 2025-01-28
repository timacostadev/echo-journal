package com.acostim.echojournal.features.create.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.features.create.presentation.components.CreateTopBar
import com.acostim.echojournal.features.home.presentation.components.AudioBar
import com.acostim.echojournal.features.home.presentation.components.LinearProgressColors
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Primary_90
import com.acostim.echojournal.ui.theme.Secondary_70

@Composable
fun CreateRoute(onNavigateUp: () -> Unit) {
    Scaffold(
        topBar = {
            CreateTopBar(
                onNavigateUp = onNavigateUp,
            )
        },
    ) { innerPadding ->
        CreateScreen(
            modifier = Modifier.padding(innerPadding),
            entryTitle = "",
            onEntryTitleChange = {
            },
        )
    }
}

@Composable
fun CreateScreen(
    modifier: Modifier = Modifier,
    entryTitle: String,
    onEntryTitleChange: (String) -> Unit,
) {
    Column(
        modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Icon(
                modifier =
                    Modifier
                        .clip(CircleShape)
                        .background(Primary_90),
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = Secondary_70,
            )

            BasicTextField(
                value = entryTitle,
                onValueChange = {
                    onEntryTitleChange(it)
                },
                textStyle = MaterialTheme.typography.headlineLarge,
                decorationBox = { innerBox ->
                    Box(
                        modifier = Modifier.weight(1f),
                    ) {
                        if (entryTitle.isBlank()) {
                            Text(
                                text = "Add Title...",
                                style = MaterialTheme.typography.headlineLarge,
                                color = Secondary_70,
                            )
                        }
                        innerBox()
                    }
                },
            )
        }

        Spacer(Modifier.height(16.dp))

        AudioBar(
            isPlaying = false,
            progress = 0.0f,
            elapsedTime = "0:00",
            totalDuration = "12:30",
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

@Preview
@Composable
private fun PreviewCreateScreen() {
    EchojournalTheme {
        Surface {
            CreateScreen(
                entryTitle = "",
                onEntryTitleChange = {
                },
            )
        }
    }
}
