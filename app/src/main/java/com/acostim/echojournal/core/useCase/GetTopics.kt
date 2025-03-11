package com.acostim.echojournal.core.useCase

import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.Topic
import kotlinx.coroutines.flow.Flow

class GetTopics(
    private val repository: JournalRepository
) {
    operator fun invoke(): Flow<List<Topic>> = repository.topics
}