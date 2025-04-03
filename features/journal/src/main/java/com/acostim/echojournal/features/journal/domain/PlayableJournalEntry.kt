package com.acostim.echojournal.features.journal.domain

import com.acostim.echojournal.domain.model.Entry
import com.acostim.echojournal.presentation.model.EntryData
import kotlinx.datetime.LocalDate

sealed interface JournalListEntry

data class PlayableJournalEntry(
    val entry: EntryData,
) : JournalListEntry

sealed interface JournalHeader : JournalListEntry {
    data object Today : JournalHeader
    data object Yesterday : JournalHeader
    data class OnDate(val date: LocalDate) : JournalHeader
}