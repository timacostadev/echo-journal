package com.acostim.echojournal.features.create.presentation.state

sealed interface CreateAction {
    data class PlayPauseAudio(val isPlaying: Boolean): CreateAction
    data class UpdateTitle(val text: String): CreateAction
    data class UpdateNewTopicName(val topicName: String): CreateAction
    data class AddNewTopic(val topicName: String): CreateAction
}