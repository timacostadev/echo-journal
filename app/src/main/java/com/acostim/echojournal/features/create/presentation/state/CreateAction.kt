package com.acostim.echojournal.features.create.presentation.state

import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.domain.SelectableMood

sealed interface CreateAction {
    data class PlayPauseAudio(val isPlaying: Boolean): CreateAction
    data class UpdateTitle(val text: String): CreateAction
    data class UpdateNewTopicName(val topicName: String): CreateAction
    data class AddNewTopicToSelection(val topic: Topic): CreateAction
    data class AddNewTopic(val topicName: String): CreateAction
    data class DeleteTopic(val topic: Topic): CreateAction
    data class UpdateDescription(val description: String): CreateAction
    data class OnMoodSelection(val isVisible: Boolean): CreateAction
    data class OnSelectedMood(val mood: SelectableMood): CreateAction
    data object OnConfirmMood: CreateAction
    data object OnSaveMoodEntry: CreateAction
    data class OnShowExitDialog(val show: Boolean): CreateAction
    data object OnExitScreen: CreateAction
}