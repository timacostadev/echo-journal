package com.acostim.echojournal.features.home.domain

import com.acostim.echojournal.features.create.presentation.viewmodel.Entry
import kotlinx.datetime.LocalDate

sealed interface JournalListEntry

data class PlayableJournalEntry(
    val entry: Entry,
) : JournalListEntry

sealed interface JournalHeader : JournalListEntry {
    data object Today : JournalHeader
    data object Yesterday : JournalHeader
    data class OnDate(val date: LocalDate) : JournalHeader
}