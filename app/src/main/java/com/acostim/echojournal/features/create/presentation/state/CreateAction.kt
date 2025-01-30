package com.acostim.echojournal.features.create.presentation.state

sealed interface CreateAction {
    data class PlayPauseAudio(val isPlaying: Boolean): CreateAction
    data class UpdateTitle(val text: String): CreateAction
    data class UpdateTopic(val topicName: String): CreateAction
}