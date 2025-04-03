package com.acostim.echojournal.domain.useCase

import com.acostim.echojournal.domain.JournalRepository
import com.acostim.echojournal.domain.model.Topic
import kotlinx.coroutines.flow.Flow

class GetTopics(
    private val repository: JournalRepository
) {
    operator fun invoke(): Flow<List<Topic>> = repository.topics
}