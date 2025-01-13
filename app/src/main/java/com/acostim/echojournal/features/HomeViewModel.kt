package com.acostim.echojournal.features

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {

    private val _recordings: MutableStateFlow<List<Recording>> = MutableStateFlow(emptyList())
    val recordings: StateFlow<List<Recording>> = _recordings

    private val _showRecordingBottomSheet: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val showRecordingBottomSheet: StateFlow<Boolean> = _showRecordingBottomSheet

    fun showBottomSheet(value: Boolean) {
        _showRecordingBottomSheet.value = value
    }

}

data class Recording(
    val title: String,
    val audio: String,
    val description: String
)