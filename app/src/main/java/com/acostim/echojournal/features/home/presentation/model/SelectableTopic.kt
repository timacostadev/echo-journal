package com.acostim.echojournal.features.home.presentation.model

import com.acostim.echojournal.core.domain.Topic

data class SelectableTopic(
    val topic: Topic,
    val isSelected: Boolean
)