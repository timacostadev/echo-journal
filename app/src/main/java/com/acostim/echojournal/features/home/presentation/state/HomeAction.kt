package com.acostim.echojournal.features.home.presentation.state

import com.acostim.echojournal.features.create.presentation.model.PlayableMoodRecording
import com.acostim.echojournal.features.home.presentation.model.SelectableMood
import com.acostim.echojournal.features.home.presentation.model.SelectableTopic

sealed interface HomeAction {
    data class OnToggleBottomSheet(val isShown: Boolean): HomeAction
    data object OnToggleAllMoodsFilter: HomeAction
    data class OnSelectMood(val mood: SelectableMood): HomeAction
    data object OnToggleAllTopicsFilter: HomeAction
    data class OnSelectTopic(val topic: SelectableTopic): HomeAction
    data class OnPlayRecording(val recording: PlayableMoodRecording): HomeAction
    data object OnStartRecording: HomeAction
    data object OnPauseRecording: HomeAction
    data object OnResumeRecording: HomeAction
    data object OnStopRecording: HomeAction
}