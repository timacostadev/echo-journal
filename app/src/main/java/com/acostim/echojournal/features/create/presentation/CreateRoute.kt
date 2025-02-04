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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.presentation.components.AddTitleTextField
import com.acostim.echojournal.features.create.presentation.components.CreateTopBar
import com.acostim.echojournal.features.create.presentation.components.TopicChip
import com.acostim.echojournal.features.create.presentation.components.TopicIcon
import com.acostim.echojournal.features.create.presentation.components.TopicSection
import com.acostim.echojournal.features.create.presentation.state.CreateAction
import com.acostim.echojournal.features.create.presentation.state.CreateUiState
import com.acostim.echojournal.features.home.presentation.components.AudioBar
import com.acostim.echojournal.features.home.presentation.components.LinearProgressColors
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Neutral_Variant_80
import com.acostim.echojournal.ui.theme.Primary_90
import com.acostim.echojournal.utils.toFormattedDuration
import org.koin.androidx.compose.koinViewModel

@Composable
fun CreateRoute(
    onNavigateUp: () -> Unit,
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
                onNavigateUp = onNavigateUp,
            )
        },
    ) { innerPadding ->
        CreateScreen(
            modifier = Modifier.padding(innerPadding),
            uiState = uiState,
            onAction = viewModel::onAction
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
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

            AddTitleTextField(
                title = uiState.title,
                onUpdateTitle = { newTitle ->
                    onAction(CreateAction.UpdateTitle(newTitle))
                }
            )

            Spacer(Modifier.height(32.dp))

            AudioBar(
                isPlaying = uiState.isPlaying,
                progress = 0.0f,
                elapsedTime = uiState.elapsedTime.toFormattedDuration(),
                totalDuration = uiState.totalDuration.toFormattedDuration(),
                linearProgressColor =
                LinearProgressColors(
                    color = Mood_Sad_35,
                    trackColor = Mood_Sad_80,
                    backgroundColor = Primary_90,
                    iconColor = Mood_Sad_35,
                ),
                onPlay = {
                    onAction(CreateAction.PlayPauseAudio(isPlaying = true))
                },
            )

            Spacer(Modifier.height(32.dp))

            val topicsHeight = with(LocalDensity.current) { 81.toDp() }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                TopicIcon(
                    modifier = Modifier
                        .width(16.dp)
                        .height(topicsHeight)
                )

                uiState.topics.forEach { topic ->
                    TopicChip(
                        topic = topic,
                        onRemove = {
                            onAction(CreateAction.DeleteTopic(it))
                        }
                    )
                }

                TopicSection(
                    modifier = Modifier.height(topicsHeight),
                    topics = uiState.topics,
                    newTopicName = uiState.newTopicName,
                    onUpdateTopicName = { newTopicName ->
                        onAction(CreateAction.UpdateNewTopicName(newTopicName))
                    },
                    onAddNewTopic = { newTopicName ->
                        onAction(CreateAction.AddNewTopic(newTopicName))
                    }
                )
            }

            Spacer(Modifier.height(16.dp))

            DescriptionTextField(
                modifier = Modifier.fillMaxWidth(),
                value = uiState.description,
                onValueChange = { newDescription ->
                    onAction(CreateAction.UpdateDescription(newDescription))
                }
            )
        }
    }
}

@Composable
fun DescriptionTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
) {

    Row(modifier = modifier) {
        Icon(
            modifier = Modifier.size(16.dp),
            imageVector = Icons.Default.Create,
            tint = Neutral_Variant_80,
            contentDescription = null
        )

        Spacer(Modifier.width(8.dp))

        BasicTextField(
            modifier = Modifier.fillMaxWidth(),
            value = value,
            onValueChange = {
                onValueChange(it)
            },
            decorationBox = { innerTextField ->
                if (value.isBlank()) {
                    Box(
                        Modifier
                            .weight(1f)
                    ) {
                        Text(
                            text = "Description",
                            style = MaterialTheme.typography.bodySmall,
                            color = Neutral_Variant_80,
                        )
                    }
                }

                innerTextField()
            }
        )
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
                    topics = listOf(Topic(name = "test")),
                ),
                onAction = {

                },
            )
        }
    }
}
