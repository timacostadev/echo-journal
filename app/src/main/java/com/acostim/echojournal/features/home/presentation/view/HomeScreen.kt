package com.acostim.echojournal.features.home.presentation.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.features.create.presentation.model.Mood
import com.acostim.echojournal.features.home.domain.JournalHeader
import com.acostim.echojournal.features.home.domain.PlayableJournalEntry
import com.acostim.echojournal.features.home.domain.SelectableMood
import com.acostim.echojournal.features.home.domain.SelectableTopic
import com.acostim.echojournal.features.home.presentation.components.AllMoodsExpandableFilter
import com.acostim.echojournal.features.home.presentation.components.AllTopicsExpandableFilter
import com.acostim.echojournal.features.home.presentation.components.JournalFilterChip
import com.acostim.echojournal.features.home.presentation.components.JournalEntryItem
import com.acostim.echojournal.features.home.presentation.viewModel.HomeUiState
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.DayOfWeekNames
import kotlinx.datetime.format.MonthNames

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    onToggleAllMoodsFilter: () -> Unit,
    onSelectMood: (Mood) -> Unit,
    onToggleAllTopicsFilter: () -> Unit,
    onSelectTopic: (SelectableTopic) -> Unit,
    onPlayEntry: (PlayableJournalEntry) -> Unit,
    onPauseEntry: (PlayableJournalEntry) -> Unit
) {
    Column(
        modifier = modifier,
    ) {
        FlowRow(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            JournalFilterChip(
                selected = uiState.isAllMoodsFilterOpen,
                label = {
                    Row {
                        MoodFilterContent(uiState.selectedMoods)
                    }
                },
                onClick = {
                    onToggleAllMoodsFilter()
                },
                content = {
                    AllMoodsExpandableFilter(
                        expanded = uiState.isAllMoodsFilterOpen,
                        selectedMoods = uiState.selectedMoods,
                        onDissmiss = onToggleAllMoodsFilter,
                        onSelectMood = onSelectMood
                    )
                },
            )

            JournalFilterChip(
                selected = uiState.isAllTopicsFilterOpen,
                label = {
                    Row {
                        TopicFilterContent(uiState.topics)
                    }
                },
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

        if (uiState.entries.isEmpty()) {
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
                itemsIndexed(uiState.entries) { index, journalEntry ->
                    when (journalEntry) {
                        is JournalHeader -> {
                            Text(text = journalEntry.map())
                            Spacer(Modifier.height(8.dp))
                        }

                        is PlayableJournalEntry -> {
                            JournalEntryItem(
                                modifier = Modifier,
                                entry = journalEntry,
                                isFirst = index == 0,
                                isLast = index == uiState.entries.lastIndex || uiState.entries.getOrNull(
                                    index + 1
                                ) is JournalHeader,
                                onPlayEntry = onPlayEntry,
                                onPauseEntry = onPauseEntry
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MoodFilterContent(selectedMoods: List<Mood>) {

    if (selectedMoods.isEmpty()) {
        Text(stringResource(R.string.all_moods))
    } else {
        selectedMoods.take(2).forEach {
            Image(
                modifier = Modifier.size(22.dp),
                painter = painterResource(it.onImage),
                contentDescription = null,
            )
        }

        Spacer(Modifier.width(8.dp))

        Text(
            maxLines = 1,
            text = buildString {
                val moodNames = selectedMoods.take(2).map { stringResource(it.title) }
                append(moodNames.joinToString(", "))

                if (selectedMoods.size > 2) {
                    append(" +${selectedMoods.size - 2}")
                }
            }
        )
    }
}

@Composable
fun TopicFilterContent(topics: List<SelectableTopic>) {
    val selectedTopics = topics.filter { it.isSelected }

    if (selectedTopics.isEmpty()) {
        Text(stringResource(R.string.all_topics))
    } else {
        Text(
            maxLines = 1,
            text = buildString {
                val moodNames = selectedTopics.take(2).map { it.topic.name }
                append(moodNames.joinToString(", "))

                if (selectedTopics.size > 2) {
                    append(" +${selectedTopics.size - 2}")
                }
            }
        )

    }
}

@Composable
private fun JournalHeader.map(): String {
    val days = stringArrayResource(R.array.daysOfWeek).toList()
    val months = stringArrayResource(R.array.months).toList()

    val formatter = remember {
        LocalDate.Format {
            dayOfWeek(DayOfWeekNames(days))
            chars(", ")
            monthName(MonthNames(months))
            chars(" ")
            dayOfMonth()
        }
    }

    return when (this) {
        JournalHeader.Today -> "Today"
        JournalHeader.Yesterday -> "Yesterday"
        is JournalHeader.OnDate -> formatter.format(this.date)
    }
}
