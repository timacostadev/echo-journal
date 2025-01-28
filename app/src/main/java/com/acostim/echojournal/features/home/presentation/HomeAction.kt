package com.acostim.echojournal.features.home.presentation

sealed interface HomeAction {
    data object OnDismissBottomSheet: HomeAction
    data object OnStartRecording: HomeAction
    data object OnPauseRecording: HomeAction
    data object OnResumeRecording: HomeAction
    data object OnStopRecording: HomeAction
    data object OnRequestRecordAudioPermission: HomeAction
    data object OnRecordAudioPermissionGranted: HomeAction
}