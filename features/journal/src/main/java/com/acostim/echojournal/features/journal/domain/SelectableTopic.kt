package com.acostim.echojournal.features.journal.domain

import com.acostim.echojournal.domain.model.Topic

data class SelectableTopic(
    val topic: Topic,
    val isSelected: Boolean
)