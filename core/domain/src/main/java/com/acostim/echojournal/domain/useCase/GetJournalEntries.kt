package com.acostim.echojournal.domain.useCase

import com.acostim.echojournal.domain.JournalRepository
import com.acostim.echojournal.domain.model.Entry
import kotlinx.coroutines.flow.Flow

class GetJournalEntries(
    private val repository: JournalRepository
) {
    operator fun invoke(): Flow<List<Entry>> = repository.journalEntries
}