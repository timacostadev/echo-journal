package com.acostim.echojournal.core.useCase

import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.features.create.presentation.viewmodel.Entry
import kotlinx.coroutines.flow.Flow

class GetJournalEntries(
    private val repository: JournalRepository
) {
    operator fun invoke(): Flow<List<Entry>> = repository.journalEntries
}