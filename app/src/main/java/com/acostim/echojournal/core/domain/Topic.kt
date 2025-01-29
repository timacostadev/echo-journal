package com.acostim.echojournal.core.domain

import java.util.UUID

data class Topic(
    val id: String = UUID.randomUUID().toString(),
    val name: String
)