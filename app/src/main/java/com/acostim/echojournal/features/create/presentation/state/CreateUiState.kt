package com.acostim.echojournal.features.create.presentation.state

data class CreateUiState(
    val title: String = "",
    val elapsedTime: Long = 0L,
    val totalDuration: Long = 0L,
)
