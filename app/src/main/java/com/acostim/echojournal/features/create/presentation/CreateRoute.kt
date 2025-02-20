package com.acostim.echojournal.features.create.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.common.ObserveAsEvent
import com.acostim.echojournal.features.create.presentation.components.AddMoodSection
import com.acostim.echojournal.features.create.presentation.components.CreateTopBar
import com.acostim.echojournal.features.create.presentation.components.DescriptionTextField
import com.acostim.echojournal.features.create.presentation.components.ExitDialog
import com.acostim.echojournal.features.create.presentation.components.MoodSelector
import com.acostim.echojournal.features.create.presentation.components.TopicChip
import com.acostim.echojournal.features.create.presentation.components.TopicIcon
import com.acostim.echojournal.features.create.presentation.components.TopicSection
import com.acostim.echojournal.features.create.presentation.state.CreateAction
import com.acostim.echojournal.features.create.presentation.state.CreateEvent
import com.acostim.echojournal.features.create.presentation.state.CreateUiState
import com.acostim.echojournal.features.home.presentation.components.AudioBar
import com.acostim.echojournal.features.home.presentation.components.LinearProgressColors
import com.acostim.echojournal.ui.components.SaveButton
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Mood_Excited_35
import com.acostim.echojournal.ui.theme.Mood_Excited_80
import com.acostim.echojournal.ui.theme.Mood_Excited_95
import com.acostim.echojournal.ui.theme.Mood_Neutral_35
import com.acostim.echojournal.ui.theme.Mood_Neutral_80
import com.acostim.echojournal.ui.theme.Mood_Neutral_95
import com.acostim.echojournal.ui.theme.Mood_Peaceful_35
import com.acostim.echojournal.ui.theme.Mood_Peaceful_80
import com.acostim.echojournal.ui.theme.Mood_Peaceful_95
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Mood_Sad_95
import com.acostim.echojournal.ui.theme.Mood_Stressed_35
import com.acostim.echojournal.ui.theme.Mood_Stressed_80
import com.acostim.echojournal.ui.theme.Mood_Stressed_95
import com.acostim.echojournal.ui.theme.Primary_30
import com.acostim.echojournal.ui.theme.Primary_90
import com.acostim.echojournal.utils.toFormattedDuration
import org.koin.androidx.compose.koinViewModel

@Composable
fun CreateRoute(
    onNavigateUp: () -> Unit,
    onNavigateToTopics: () -> Unit,
    filePath: String,
    viewModel: CreateViewModel = koinViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LifecycleEventEffect(
        Lifecycle.Event.ON_START
    ) {
        viewModel.onArgumentReceived(filePath)
    }

    Scaffold(
        topBar = {
            CreateTopBar(
                onNavigateUp = {
                    viewModel.onAction(CreateAction.OnShowExitDialog(true))
                })
        },
    ) { innerPadding ->

        if (uiState.shouldShowExitDialog) {
            ExitDialog(
                onDismiss = {
                    viewModel.onAction(CreateAction.OnShowExitDialog(false))
                },
                onConfirm = {
                    viewModel.onAction(CreateAction.OnExitScreen)
                }
            )
        }

        CreateScreen(
            modifier = Modifier.padding(innerPadding),
            uiState = uiState,
            onAction = viewModel::onAction
        )
    }

    ObserveAsEvent(viewModel.events) { event ->
        when (event) {
            is CreateEvent.OnNavigateBack -> {
                onNavigateUp()
            }

            is CreateEvent.OnNavigateToTopics -> {
                onNavigateToTopics()
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CreateScreen(
    modifier: Modifier = Modifier,
    uiState: CreateUiState,
    onAction: (CreateAction) -> Unit
) {
    Box(
        modifier
            .fillMaxSize()
            .padding(top = 16.dp, start = 16.dp, end = 16.dp),
    ) {
        Column {
            AddMoodSection(
                title = uiState.title,
                selectedMood = uiState.selectedMood,
                onMoodSelection = {
                    onAction(CreateAction.OnMoodSelection(true))
                },
                onUpdateTitle = { newTitle ->
                    onAction(CreateAction.UpdateTitle(newTitle))
                }
            )

            Spacer(Modifier.height(32.dp))

            AudioBar(
                isPlaying = uiState.isPlaying,
                progress = (uiState.elapsedTime.toFloat() / uiState.totalDuration.toFloat()).coerceIn(
                    0f,
                    1f
                ),
                elapsedTime = uiState.elapsedTime.toFormattedDuration(),
                totalDuration = uiState.totalDuration.toFormattedDuration(),
                linearProgressColor = getAudioBarColor(uiState.selectedMood?.type),
                onPlay = {
                    onAction(CreateAction.PlayPauseAudio(isPlaying = true))
                },
            )

            Spacer(Modifier.height(32.dp))

            val topicsHeight = with(LocalDensity.current) { 81.toDp() }

            FlowRow(
                modifier = Modifier.padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                TopicIcon(
                    modifier = Modifier
                        .width(16.dp)
                        .height(topicsHeight)
                )

                uiState.selectedTopics.forEach { topic ->
                    TopicChip(
                        topic = topic,
                        onRemove = {
                            onAction(CreateAction.DeleteTopic(it))
                        }
                    )
                }

                TopicSection(
                    modifier = Modifier.height(topicsHeight),
                    topics = uiState.allTopics,
                    newTopicName = uiState.newTopicName,
                    onUpdateTopicName = { newTopicName ->
                        onAction(CreateAction.UpdateNewTopicName(newTopicName))
                    },
                    onSelectTopic = {
                        onAction(CreateAction.AddNewTopicToSelection(it))
                    },
                    onAddNewTopic = { newTopicName ->
                        onAction(CreateAction.AddNewTopic(newTopicName))
                    }
                )
            }

            Spacer(Modifier.height(20.dp))

            DescriptionTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                value = uiState.description,
                onValueChange = { newDescription ->
                    onAction(CreateAction.UpdateDescription(newDescription))
                }
            )

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Primary_90,
                        contentColor = Primary_30
                    ),
                    onClick = {
                        onAction(CreateAction.OnShowExitDialog(true))
                    }) {
                    Text(stringResource(R.string.cancel))
                }

                SaveButton(
                    modifier = Modifier.weight(1f),
                    enabled = true,
                    withIcon = false,
                    saveBtnText = stringResource(R.string.save),
                    onClick = {
                        onAction(CreateAction.OnSaveMoodEntry)
                    },
                )
            }

            if (uiState.isMoodSelectorVisible) {
                MoodSelector(
                    availableMoods = uiState.availableMoods,
                    selectedMood = uiState.selectedMood,
                    onMoodSelected = {
                        onAction(CreateAction.OnSelectedMood(it))
                    },
                    onDismiss = {
                        onAction(CreateAction.OnMoodSelection(false))
                    },
                    onSave = {
                        onAction(CreateAction.OnConfirmMood)
                    }
                )
            }
        }
    }
}

@Composable
fun getAudioBarColor(type: MoodType?): LinearProgressColors {
    return when (type) {
        MoodType.EXCITED -> {
            LinearProgressColors(
                color = Mood_Excited_35,
                trackColor = Mood_Excited_80,
                backgroundColor = Mood_Excited_95,
                iconColor = Mood_Excited_35,
            )
        }

        MoodType.PEACEFUL -> {
            LinearProgressColors(
                color = Mood_Peaceful_35,
                trackColor = Mood_Peaceful_80,
                backgroundColor = Mood_Peaceful_95,
                iconColor = Mood_Peaceful_35,
            )
        }

        MoodType.NEUTRAL -> {
            LinearProgressColors(
                color = Mood_Neutral_35,
                trackColor = Mood_Neutral_80,
                backgroundColor = Mood_Neutral_95,
                iconColor = Mood_Neutral_35,
            )
        }

        MoodType.SAD -> {
            LinearProgressColors(
                color = Mood_Sad_35,
                trackColor = Mood_Sad_80,
                backgroundColor = Mood_Sad_95,
                iconColor = Mood_Sad_35,
            )
        }

        MoodType.STRESSED -> {
            LinearProgressColors(
                color = Mood_Stressed_35,
                trackColor = Mood_Stressed_80,
                backgroundColor = Mood_Stressed_95,
                iconColor = Mood_Stressed_35,
            )
        }

        null -> {
            LinearProgressColors(
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.inversePrimary,
                backgroundColor = MaterialTheme.colorScheme.inverseOnSurface,
                iconColor = MaterialTheme.colorScheme.primary,
            )
        }
    }

}

@Preview
@Composable
private fun PreviewCreateScreen() {
    EchojournalTheme {
        Surface(Modifier.fillMaxSize()) {
            CreateScreen(
                modifier = Modifier.fillMaxSize(),
                uiState = CreateUiState(
                    allTopics = listOf(Topic(name = "test")),
                ),
                onAction = {

                },
            )
        }
    }
}
