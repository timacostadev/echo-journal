package com.acostim.echojournal.features.home.domain

import com.acostim.echojournal.core.domain.Topic

data class SelectableTopic(
    val topic: Topic,
    val isSelected: Boolean
)