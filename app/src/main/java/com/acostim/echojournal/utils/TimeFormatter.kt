package com.acostim.echojournal.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

fun Long.toDate(): Date = Date(this)

fun Long.toHourFormat(): String {
    val date = this.toDate()
    val format = SimpleDateFormat("HH:mm", Locale.getDefault())
    return format.format(date)
}

fun Long.toFormattedDuration(showMillis: Boolean = false): String {
    val hours = TimeUnit.MILLISECONDS.toHours(this)
    val minutes = TimeUnit.MILLISECONDS.toMinutes(this) % 60
    val seconds = TimeUnit.MILLISECONDS.toSeconds(this) % 60
    val millis = this % 1000 / 10 // Extracts only the first 2 digits of milliseconds

    return if (showMillis) {
        if (hours > 0) {
            String.format(Locale.getDefault(), "%02d:%02d:%02d.%02d", hours, minutes, seconds, millis) // hh:mm:ss.ms
        } else {
            String.format(Locale.getDefault(), "%02d:%02d.%02d", minutes, seconds, millis) // mm:ss.ms
        }
    } else {
        if (hours > 0) {
            String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds) // hh:mm:ss
        } else {
            String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds) // mm:ss
        }
    }
}
