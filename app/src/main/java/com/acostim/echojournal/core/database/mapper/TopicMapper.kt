package com.acostim.echojournal.core.database.mapper

import com.acostim.echojournal.core.database.model.TopicEntity
import com.acostim.echojournal.domain.model.Topic

fun TopicEntity.toModel() =
    Topic(
        id = id,
        name = name
    )

fun Topic.toEntity() =
    TopicEntity(
        id = id,
        name = name
    )
