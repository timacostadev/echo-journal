package com.acostim.echojournal.features.home.presentation.state

sealed interface HomeAction {
    data class OnToggleBottomSheet(val isShown: Boolean): HomeAction
    data object OnStartRecording: HomeAction
    data object OnPauseRecording: HomeAction
    data object OnResumeRecording: HomeAction
    data object OnStopRecording: HomeAction
}