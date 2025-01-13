package com.acostim.echojournal.features

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.acostim.echojournal.features.components.EchoFloatingActionButton
import com.acostim.echojournal.features.components.EchoTopbar
import com.acostim.echojournal.ui.theme.EchojournalTheme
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
            EchoFloatingActionButton(onClick = {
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
                onDismissRequest = {
                    coroutineScope.launch {
                        sheetState.hide()
                    }
                }
            ) {
                Column {
                    Text("Recording your memories...")

                    Text("1:30:45")

                    Row {
                        IconButton(
                            onClick = {}
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = null
                            )
                        }

                        IconButton(
                            onClick = {}
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null
                            )
                        }

                        IconButton(
                            onClick = {}
                        ) {
                            Icon(
                                imageVector = Icons.Default.Pause,
                                contentDescription = null
                            )
                        }
                    }
                }
            }
        }
    }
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