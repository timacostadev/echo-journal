package com.acostim.echojournal.features.create.presentation.state

import androidx.annotation.DrawableRes
import com.acostim.echojournal.core.domain.Topic

data class CreateUiState(
    val title: String = "",
    val elapsedTime: Long = 0L,
    val totalDuration: Long = 0L,
    val topics: List<Topic> = emptyList(),
    val newTopicName: String = "",
    val isPlaying: Boolean = false,
    val description: String = "",
    val isMoodSelectorVisible: Boolean = false,
    val availableMoods: List<SelectableMood> = emptyList()
)

data class SelectableMood(
    @DrawableRes val offImage: Int,
    @DrawableRes val onImage: Int,
    val title: String,
    val isSelected: Boolean
)
