package com.acostim.echojournal.features.home.presentation.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.features.home.presentation.components.AllMoodsExpandableFilter
import com.acostim.echojournal.features.home.presentation.components.AllTopicsExpandableFilter
import com.acostim.echojournal.features.home.presentation.components.EchoFilterChip
import com.acostim.echojournal.features.home.presentation.components.MoodEntryComponent
import com.acostim.echojournal.features.home.presentation.model.MoodRecordingHeader
import com.acostim.echojournal.features.home.presentation.model.PlayableMoodRecording
import com.acostim.echojournal.features.home.presentation.model.SelectableMood
import com.acostim.echojournal.features.home.presentation.model.SelectableTopic
import com.acostim.echojournal.features.home.presentation.viewModel.HomeUiState

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    onToggleAllMoodsFilter: () -> Unit,
    onSelectMood: (SelectableMood) -> Unit,
    onToggleAllTopicsFilter: () -> Unit,
    onSelectTopic: (SelectableTopic) -> Unit,
    onPlayRecording: (PlayableMoodRecording) -> Unit,
) {
    Column(
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            EchoFilterChip(
                selected = uiState.isAllMoodsFilterOpen,
                label = stringResource(R.string.all_moods),
                onClick = {
                    onToggleAllMoodsFilter()
                },
                content = {
                    AllMoodsExpandableFilter(
                        expanded = uiState.isAllMoodsFilterOpen,
                        selectableMoods = uiState.moods,
                        onDissmiss = onToggleAllMoodsFilter,
                        onSelectMood = onSelectMood
                    )
                },
            )

            EchoFilterChip(
                selected = uiState.isAllTopicsFilterOpen,
                label = stringResource(R.string.all_topics),
                onClick = {
                    onToggleAllTopicsFilter()
                },
                content = {
                    AllTopicsExpandableFilter(
                        expanded = uiState.isAllTopicsFilterOpen,
                        topics = uiState.topics,
                        onDissmiss = onToggleAllTopicsFilter,
                        onSelectTopic = onSelectTopic
                    )
                },
            )
        }

        if (uiState.recordings.isEmpty()) {
            EmptyHomeScreen(
                modifier = Modifier.fillMaxSize()
            )
        } else {
            LazyColumn(
                modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                itemsIndexed(uiState.recordings) { index, moodRecording ->
                    when (moodRecording) {
                        is MoodRecordingHeader -> {
                            Text(text = moodRecording.map())
                        }

                        is PlayableMoodRecording -> {
                            MoodEntryComponent(
                                modifier = Modifier,
                                moodRecording = moodRecording,
                                isFirst = index == 0,
                                isLast = index == uiState.recordings.lastIndex,
                                onPlayRecording = onPlayRecording,
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun MoodRecordingHeader.map(): String {
    return when (this) {
        MoodRecordingHeader.Today -> "Today"
        MoodRecordingHeader.Yesterday -> "Yesterday"
        is MoodRecordingHeader.OnDate -> this.date.toString()
    }
}
