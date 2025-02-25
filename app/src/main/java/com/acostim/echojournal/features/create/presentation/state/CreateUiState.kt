package com.acostim.echojournal.features.create.presentation.state

import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.features.create.presentation.model.SelectableMood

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
    val availableMoods: List<SelectableMood> = emptyList(),
    val selectedMood: SelectableMood? = null,
    val shouldShowExitDialog: Boolean = false
)

