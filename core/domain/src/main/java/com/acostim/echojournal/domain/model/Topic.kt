package com.acostim.echojournal.domain.model

import java.util.UUID

data class Topic(
    val id: String = UUID.randomUUID().toString(),
    val name: String
)