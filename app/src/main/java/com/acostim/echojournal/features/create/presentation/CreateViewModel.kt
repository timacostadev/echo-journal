package com.acostim.echojournal.features.create.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.features.create.data.CreateRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

data class CreateUiState(
    val title: String = "",
    val elapsedTime: Long = 0L,
    val totalDuration: Long = 0L,
)

class CreateViewModel(
    private val repository: CreateRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<CreateUiState> = MutableStateFlow(CreateUiState())
    val uiState: StateFlow<CreateUiState> =
        _uiState
            .onStart {
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = CreateUiState(),
            )

//    private fun loadMoodRecordingFile(val file = repository.getMoodRecordingFilePath())
}
