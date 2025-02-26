package com.acostim.echojournal.features.home.presentation.state

import com.acostim.echojournal.features.create.presentation.model.PlayableMoodRecording
import com.acostim.echojournal.features.home.presentation.components.RecordingState
import com.acostim.echojournal.features.home.presentation.model.SelectableMood
import com.acostim.echojournal.features.home.presentation.model.SelectableTopic

data class HomeUiState(
    val moods: List<SelectableMood> = emptyList(),
    val isAllMoodsFilterOpen: Boolean = false,
    val topics: List<SelectableTopic> = emptyList(),
    val isAllTopicsFilterOpen: Boolean = false,
    val recordings: List<PlayableMoodRecording> = emptyList(),
    val onToggleBottomSheet: Boolean = false,
    val recordingState: RecordingState = RecordingState.Idle,
    val recordingDuration: Long = 0L,
)