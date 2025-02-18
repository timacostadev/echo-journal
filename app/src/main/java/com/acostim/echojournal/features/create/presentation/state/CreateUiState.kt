package com.acostim.echojournal.features.create.presentation.state

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.Topic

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
    val selectedMood: SelectableMood? = null
)

data class SelectableMood(
    val type: MoodType,
    @DrawableRes val offImage: Int,
    @DrawableRes val onImage: Int,
    @StringRes val title: Int,
) {
    fun isSelected(type: MoodType?): Boolean = this.type == type
}

