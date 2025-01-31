package com.acostim.echojournal.features.create.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.presentation.components.CreateTopBar
import com.acostim.echojournal.features.create.presentation.components.ExpandableDropDown
import com.acostim.echojournal.features.create.presentation.components.TopicTextField
import com.acostim.echojournal.features.create.presentation.state.CreateAction
import com.acostim.echojournal.features.create.presentation.state.CreateUiState
import com.acostim.echojournal.features.home.presentation.components.AudioBar
import com.acostim.echojournal.features.home.presentation.components.LinearProgressColors
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Mood_Sad_35
import com.acostim.echojournal.ui.theme.Mood_Sad_80
import com.acostim.echojournal.ui.theme.Neutral_Variant_50
import com.acostim.echojournal.ui.theme.Primary_90
import com.acostim.echojournal.ui.theme.Secondary_70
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
            .padding(horizontal = 16.dp),
    ) {
        Column {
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
                    value = uiState.title,
                    onValueChange = {
                        onAction(CreateAction.UpdateTitle(it))
                    },
                    textStyle = MaterialTheme.typography.headlineLarge,
                    decorationBox = { innerBox ->
                        Box(
                            modifier = Modifier.weight(1f),
                        ) {
                            if (uiState.title.isBlank()) {
                                Text(
                                    text = stringResource(R.string.add_title),
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = Secondary_70,
                                    maxLines = 1,
                                )
                            }
                            innerBox()
                        }
                    },
                )
            }

            Spacer(Modifier.height(16.dp))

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

            Spacer(Modifier.height(16.dp))

            val topicsHeight = with(LocalDensity.current) { 81.toDp() }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Column(
                    modifier = Modifier
                        .width(16.dp)
                        .height(topicsHeight),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = "#",
                        style = MaterialTheme.typography.bodyMedium.copy(color = Neutral_Variant_50)
                    )
                }

                uiState.topics.forEach { topic ->
//                    TopicChip(topic) {
//                        //TODO:
//                    }
                }

                Column(
                    modifier = Modifier
                        .height(topicsHeight),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    TopicTextField(
                        topicName = uiState.newTopic,
                        onValueChange = {
                            onAction(CreateAction.UpdateNewTopicName(it))
                        }
                    )

                    ExpandableDropDown(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp),
                        expanded = uiState.newTopic.isNotBlank(),
                        content = {
                            uiState.topics.forEach {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Text(
                                        modifier = Modifier.padding(10.dp),
                                        text = "#",
                                        style = MaterialTheme.typography.bodySmall.copy(color = Neutral_Variant_50)
                                    )
                                    Text(it.name)
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onAction(CreateAction.AddNewTopic(Topic(name = uiState.newTopic)))
                                    },
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    modifier = Modifier.padding(10.dp),
                                    text = "+",
                                    style = MaterialTheme.typography.bodyLarge.copy(color = Neutral_Variant_50)
                                )
                                Text("Create '${uiState.newTopic}'")
                            }
                        }
                    )
                }
            }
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
                    topics = listOf(Topic(name = "test")),
                ),
                onAction = {

                },
            )
        }
    }
}
