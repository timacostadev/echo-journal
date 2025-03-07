package com.acostim.echojournal.core.data

import com.acostim.echojournal.core.domain.RecordingTimer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RecordingTimerImpl : RecordingTimer {
    private var isActive = false
    private val coroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var currentTimeStamp = 0L
    private var accumulatedTime = 0L
    private val _millis = MutableStateFlow(0L)
    override val millis = _millis.asStateFlow()

    override fun start() {
        if (!isActive) {
            isActive = true
            currentTimeStamp = System.currentTimeMillis()
            coroutineScope.launch {
                while (isActive) {
                    val currentTime = System.currentTimeMillis()
                    _millis.value = accumulatedTime + (currentTime - currentTimeStamp)
                    delay(10L)
                }
            }
        }
    }

    override fun pause() {
        if (isActive) {
            accumulatedTime = _millis.value
            isActive = false
        }
    }

    override fun reset() {
        isActive = false
        _millis.value = 0L
    }
}