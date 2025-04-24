package com.acostim.echojournal.features.journal.presentation.view

import android.Manifest
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.acostim.echojournal.core.presentation.R
import com.acostim.echojournal.features.journal.presentation.components.CircularActionButton
import com.acostim.echojournal.features.journal.presentation.components.HomeTopBar
import com.acostim.echojournal.features.journal.presentation.components.RecordingButton
import com.acostim.echojournal.features.journal.presentation.components.RecordingState
import com.acostim.echojournal.features.journal.presentation.viewModel.HomeAction
import com.acostim.echojournal.features.journal.presentation.viewModel.HomeEvent
import com.acostim.echojournal.features.journal.presentation.viewModel.HomeViewModel
import com.acostim.echojournal.presentation.components.EchoModalBottomSheet
import com.acostim.echojournal.presentation.theme.EchojournalTheme
import com.acostim.echojournal.presentation.theme.Error_20
import com.acostim.echojournal.presentation.utils.ObserveAsEvent
import com.acostim.echojournal.presentation.utils.checkAndRequestPermission
import org.koin.androidx.compose.koinViewModel
import com.acostim.echojournal.presentation.theme.PrimaryGradient
import com.acostim.echojournal.presentation.theme.Error_95
import com.acostim.echojournal.presentation.theme.Primary_40
import com.acostim.echojournal.presentation.theme.Primary_60
import com.acostim.echojournal.presentation.theme.Primary_90
import com.acostim.echojournal.presentation.utils.toFormattedDuration

@Composable
fun HomeRoute(
    isOpenedViaWidget: Boolean,
    navigateToCreate: (String) -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        if (isOpenedViaWidget) {
            viewModel.onAction(HomeAction.OnRequestAudioPermission)
            viewModel.onAction(HomeAction.OnToggleBottomSheet(isShown = true))
        }
    }

    val permissionLauncher =
        rememberAudioPermissionLauncher(
            onPermissionGranted = {
                viewModel.onAction(HomeAction.OnToggleBottomSheet(isShown = true))
            },
            onPermissionDenied = {
                //DO NOTHING
            },
        )

    Scaffold(
        topBar = {
            HomeTopBar()
        },
        floatingActionButton = {
            CircularActionButton(
                modifier = Modifier.size(56.dp),
                brush = PrimaryGradient,
                contentColor = Color.White,
                imageVector = Icons.Default.Add,
                onClick = {
                    viewModel.onAction(HomeAction.OnRequestAudioPermission)
                },
            )
        },
    ) { innerPadding ->
        HomeScreen(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            uiState = uiState,
            onToggleAllMoodsFilter = {
                viewModel.onAction(HomeAction.OnToggleAllMoodsFilter)
            },
            onSelectMood = {
                viewModel.onAction(HomeAction.OnSelectMood(it))
            },
            onToggleAllTopicsFilter = {
                viewModel.onAction(HomeAction.OnToggleAllTopicsFilter)
            },
            onSelectTopic = {
                viewModel.onAction(HomeAction.OnSelectTopic(it))
            },
            onPlayEntry = {
                viewModel.onAction(HomeAction.OnPlayEntry(it))
            },
            onPauseEntry = {
                viewModel.onAction(HomeAction.OnPauseEntry(it))
            }
        )
    }

    if (uiState.onToggleBottomSheet) {
        HomeModalBottomSheet(
            recordingState = uiState.recordingState,
            elapsedRecordingTime = uiState.recordingTime.toFormattedDuration(showMillis = true),
            onAction = viewModel::onAction,
        )
    }

    ObserveAsEvent(viewModel.events) { event ->
        when (event) {
            HomeEvent.RequestRecordAudioPermission -> {
                checkAndRequestPermission(
                    context = context,
                    permission = Manifest.permission.RECORD_AUDIO,
                    onGranted = {
                        viewModel.onAction(HomeAction.OnToggleBottomSheet(isShown = true))
                    },
                    onDenied = {
                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    }
                )
            }

            is HomeEvent.OnNavigateToCreateMood -> {
                navigateToCreate(event.draftId)
            }
        }
    }
}

@Composable
fun rememberAudioPermissionLauncher(
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit,
): ManagedActivityResultLauncher<String, Boolean> =
    rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            onPermissionGranted()
        } else {
            onPermissionDenied()
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeModalBottomSheet(
    recordingState: RecordingState,
    elapsedRecordingTime: String,
    onAction: (HomeAction) -> Unit,
) {
    EchoModalBottomSheet(
        onDismissRequest = {
            onAction(HomeAction.OnToggleBottomSheet(false))
        }
    ) {
        RecordingBottomSheetContent(
            currentRecordingState = recordingState,
            elapsedRecordingTime = elapsedRecordingTime,
            onRecord = {
                when (recordingState) {
                    is RecordingState.Idle -> {
                        onAction(HomeAction.OnStartRecording)
                    }

                    is RecordingState.Paused -> {
                        onAction(HomeAction.OnResumeRecording)
                    }

                    else -> {
                        onAction(HomeAction.OnStopRecording)
                    }
                }
            },
            onPauseOrStop = {
                if (recordingState == RecordingState.Recording) {
                    onAction(HomeAction.OnPauseRecording)
                } else {
                    onAction(HomeAction.OnStopRecording)
                }
            },
            onClose = {
                onAction(HomeAction.OnCancelRecording)
            },
        )
    }
}

@Composable
fun RecordingBottomSheetContent(
    currentRecordingState: RecordingState,
    elapsedRecordingTime: String = "00:00:00",
    onRecord: () -> Unit,
    onPauseOrStop: () -> Unit,
    onClose: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            modifier = Modifier.padding(bottom = 12.dp),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            text = stringResource(R.string.recording_your_memories),
        )

        Text(
            text = elapsedRecordingTime,
            modifier = Modifier.padding(bottom = 40.dp),
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement =
                Arrangement.spacedBy(
                    40.dp,
                    Alignment.CenterHorizontally,
                ),
            modifier = Modifier.fillMaxWidth(),
        ) {
            CircularActionButton(
                modifier = Modifier.size(54.dp),
                containerColor = Error_95,
                contentColor = Error_20,
                imageVector = Icons.Default.Close,
                onClick = {
                    onClose()
                },
            )

            RecordingButton(
                state = currentRecordingState,
                onRecording = {
                    onRecord()
                },
                gradientColors = listOf(Primary_60, Primary_40),
            )

            CircularActionButton(
                modifier = Modifier.size(54.dp),
                onClick = {
                    onPauseOrStop()
                },
                containerColor = Primary_90,
                contentColor = Primary_40,
                imageVector = if (currentRecordingState == RecordingState.Recording) Icons.Default.Pause else Icons.Default.Check,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewEmptyHomeScreen() {
    EchojournalTheme {
        EmptyHomeScreen()
    }
}
