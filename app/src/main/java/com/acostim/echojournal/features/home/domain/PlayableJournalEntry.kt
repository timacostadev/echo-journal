package com.acostim.echojournal.features.home.domain

import com.acostim.echojournal.core.domain.JournalEntry
import kotlinx.datetime.LocalDate

sealed interface JournalListEntry

data class PlayableJournalEntry(
    val entry: JournalEntry,
    val isPlaying: Boolean = false,
    val elapsedTime: Long = 0L,
) : JournalListEntry {
    fun isPlaying(id: String): Boolean {
        return id == entry.id && isPlaying
    }
}

sealed interface JournalHeader : JournalListEntry {
    data object Today : JournalHeader
    data object Yesterday : JournalHeader
    data class OnDate(val date: LocalDate) : JournalHeader
}