package com.acostim.echojournal.features.create.presentation.state

import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.presentation.model.MoodChoice

data class CreateUiState(
    val title: String = "",
    val elapsedTime: Long = 0L,
    val totalDuration: Long = 0L,
    val selectedTopics: List<Topic> = emptyList(),
    val allTopics: List<Topic> = emptyList(),
    val newTopicName: String = "",
    val isPlaying: Boolean = false,
    val description: String = "",
    val isMoodSelectorVisible: Boolean = false,
    val availableMoods: List<MoodChoice> = emptyList(),
    val selectedMood: MoodChoice? = null,
    val shouldShowExitDialog: Boolean = false
)

