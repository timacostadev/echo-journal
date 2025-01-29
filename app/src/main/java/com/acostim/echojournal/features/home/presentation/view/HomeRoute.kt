package com.acostim.echojournal.features.home.presentation.view

import android.Manifest
import android.content.Context
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.acostim.echojournal.R
import com.acostim.echojournal.features.common.ObserveAsEvent
import com.acostim.echojournal.features.home.presentation.state.HomeAction
import com.acostim.echojournal.features.home.presentation.state.HomeEvent
import com.acostim.echojournal.features.home.presentation.viewModel.HomeViewModel
import com.acostim.echojournal.features.home.presentation.components.CircularActionButton
import com.acostim.echojournal.features.home.presentation.components.HomeTopBar
import com.acostim.echojournal.features.home.presentation.components.RecordingButton
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Error_20
import com.acostim.echojournal.ui.theme.Error_95
import com.acostim.echojournal.ui.theme.PrimaryGradient
import com.acostim.echojournal.ui.theme.Primary_40
import com.acostim.echojournal.ui.theme.Primary_60
import com.acostim.echojournal.ui.theme.Primary_90
import com.acostim.echojournal.utils.checkAndRequestPermission
import com.acostim.echojournal.utils.toFormattedDuration
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeRoute(
    navigateToCreate: (String) -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState()

    val permissionLauncher =
        rememberAudioPermissionLauncher(
            onPermissionGranted = {
                viewModel.onAction(HomeAction.OnStartRecording)
            },
            onPermissionDenied = {
                //do nothing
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
                    viewModel.onAction(HomeAction.OnToggleBottomSheet(true))
                },
            )
        },
    ) { innerPadding ->
        if (uiState.recordings.isEmpty()) {
            EmptyHomeScreen(
                modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        } else {
            HomeScreen(
                modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                uiState = uiState,
                onPlayRecording = {
                    viewModel.playRecording(it)
                },
            )
        }

        if (uiState.onToggleBottomSheet) {
            HomeModalBottomSheet(
                sheetState = sheetState,
                permissionLauncher = permissionLauncher,
                recordingState = uiState.recordingState,
                elapsedRecordingTime = uiState.recordingDuration.toFormattedDuration(showMillis = true),
                context = context,
                onAction = viewModel::onAction,
            )
        }

        ObserveAsEvent(viewModel.events) { event ->
            when (event) {
                is HomeEvent.OnNavigateToCreateMood -> {
                    navigateToCreate(event.filePath)
                }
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
    sheetState: SheetState,
    recordingState: RecordingState,
    permissionLauncher: ManagedActivityResultLauncher<String, Boolean>,
    elapsedRecordingTime: String,
    context: Context,
    onAction: (HomeAction) -> Unit,
) {
    ModalBottomSheet(
        sheetState = sheetState,
        modifier =
        Modifier
            .fillMaxHeight()
            .windowInsetsPadding(WindowInsets(0.dp)),
        onDismissRequest = {
            onAction(HomeAction.OnToggleBottomSheet(false))
        },
    ) {
        RecordingBottomSheetContent(
            currentRecordingState = recordingState,
            elapsedRecordingTime = elapsedRecordingTime,
            onRecord = {
                checkAndRequestPermission(
                    context = context,
                    permission = Manifest.permission.RECORD_AUDIO,
                    onGranted = {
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
                    onDenied = {
                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    },
                )
            },
            onPauseOrStop = {
                if (recordingState == RecordingState.Recording) {
                    onAction(HomeAction.OnPauseRecording)
                } else {
                    onAction(HomeAction.OnStopRecording)
                }
            },
            onClose = {
                onAction(HomeAction.OnStopRecording)
                onAction(HomeAction.OnToggleBottomSheet(false))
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
