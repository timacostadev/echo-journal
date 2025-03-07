package com.acostim.echojournal.core.data

import com.acostim.echojournal.core.domain.RecordingTimer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RecordingTimerImpl : RecordingTimer {
    private var isActive = false
    private val coroutineScope = CoroutineScope(Dispatchers.IO)
    private var timeStamp = 0L
    private val _millis = MutableStateFlow(0L)
    override val millis = _millis.asStateFlow()

    override fun start() {
        if (!isActive) {
            isActive = true
            timeStamp = System.currentTimeMillis()
            coroutineScope.launch {
                while (isActive) {
                    delay(10L)
                    _millis.value += System.currentTimeMillis() - timeStamp
                    timeStamp = System.currentTimeMillis()
                }
            }
        }
    }

    override fun pause() {
        if (isActive) {
            isActive = false
        }
    }

    override fun reset() {
        isActive = false
        _millis.value = 0L
    }
}