package com.acostim.echojournal.features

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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.acostim.echojournal.R
import com.acostim.echojournal.features.components.CircularActionButton
import com.acostim.echojournal.features.components.EchoTopbar
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Error_20
import com.acostim.echojournal.ui.theme.Error_95
import com.acostim.echojournal.ui.theme.PrimaryGradient
import com.acostim.echojournal.ui.theme.Primary_40
import com.acostim.echojournal.ui.theme.Primary_60
import com.acostim.echojournal.ui.theme.Primary_90
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeRoute(
    viewModel: HomeViewModel = koinViewModel()
) {

    val recordings by viewModel.recordings.collectAsStateWithLifecycle()
    val showBottomSheet by viewModel.showRecordingBottomSheet.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            EchoTopbar()
        },
        floatingActionButton = {
            CircularActionButton(
                modifier = Modifier.size(56.dp),
                brush = PrimaryGradient,
                contentColor = Color.White,
                imageVector = Icons.Default.Add,
                onClick = {
                //viewModel.showBottomSheet(true)
                coroutineScope.launch {
                    sheetState.show()
                }
            })
        }
    ) { innerPadding ->
        if (recordings.isEmpty()) {
            EmptyHomeScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        } else {
            HomeScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                recordings = recordings
            )
        }

        if (sheetState.isVisible) {
            ModalBottomSheet(
                sheetState = sheetState,
                modifier = Modifier
                    .fillMaxHeight()
                    .windowInsetsPadding(WindowInsets(0.dp)),
                onDismissRequest = {
                    coroutineScope.launch {
                        sheetState.hide()
                    }
                }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        modifier = Modifier.padding(bottom = 12.dp),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        text = stringResource(R.string.recording_your_memories)
                    )

                    Text(
                        "01:30:45",
                        modifier = Modifier.padding(bottom = 40.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(
                            40.dp,
                            Alignment.CenterHorizontally
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        CircularActionButton(
                            modifier = Modifier.size(54.dp),
                            containerColor = Error_95,
                            contentColor = Error_20,
                            imageVector = Icons.Default.Close,
                            onClick = {
                                //viewModel.showBottomSheet(true)
                                coroutineScope.launch {
                                    sheetState.show()
                                }
                            }
                        )

                        CircularActionButton(
                            modifier = Modifier.size(80.dp),
                            brush = PrimaryGradient,
                            contentColor = Color.White,
                            imageVector = Icons.Default.Mic,
                            onClick = {
                                //viewModel.showBottomSheet(true)
                                coroutineScope.launch {
                                    sheetState.show()
                                }
                            }
                        )

                        CircularActionButton(
                            modifier = Modifier.size(54.dp),
                            onClick = {},
                            containerColor = Primary_90,
                            contentColor = Primary_40,
                            imageVector = Icons.Default.Pause
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RecordingButton() {
    CircularActionButton(
        modifier = Modifier.size(80.dp),
        brush = PrimaryGradient,
        contentColor = Color.White,
        imageVector = Icons.Default.Mic,
        onClick = {

        }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewEmptyHomeScreen() {
    EchojournalTheme {
        EmptyHomeScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTest() {
    EchojournalTheme {
        HomeScreen(
            modifier = Modifier.fillMaxSize(),
            recordings = emptyList()
        )
    }
}