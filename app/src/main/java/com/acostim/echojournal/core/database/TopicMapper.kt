package com.acostim.echojournal.core.database

import com.acostim.echojournal.core.domain.Topic

fun TopicEntity.toTopic() =
    Topic(
        id = id,
        name = name
    )

fun Topic.toEntity() =
    TopicEntity(
        id = id,
        name = name
    )
