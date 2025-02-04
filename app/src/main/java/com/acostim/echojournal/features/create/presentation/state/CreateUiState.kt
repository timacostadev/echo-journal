package com.acostim.echojournal.features.create.presentation.state

import com.acostim.echojournal.core.domain.Topic

data class CreateUiState(
    val title: String = "",
    val elapsedTime: Long = 0L,
    val totalDuration: Long = 0L,
    val topics: List<Topic> = emptyList(),
    val newTopicName: String = "",
    val isPlaying: Boolean = false,
    val description: String = ""
)
