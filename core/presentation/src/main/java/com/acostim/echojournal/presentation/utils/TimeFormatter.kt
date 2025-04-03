package com.acostim.echojournal.presentation.utils

import kotlinx.datetime.LocalDateTime
import java.util.Locale
import java.util.concurrent.TimeUnit

fun LocalDateTime.toFormattedDate(): String {
    return "%02d %s %04d %02d-%02d-%02d".format(
        this.dayOfMonth,
        this.month.name.lowercase().replaceFirstChar { it.uppercaseChar() },
        this.year,
        this.hour,
        this.minute,
        this.second
    )
}

fun LocalDateTime.formatToTime(): String {
    return "%02d:%02d".format(this.hour, this.minute)
}

fun Long.toFormattedDuration(showMillis: Boolean = false): String {
    val hours = TimeUnit.MILLISECONDS.toHours(this)
    val minutes = TimeUnit.MILLISECONDS.toMinutes(this) % 60
    val seconds = TimeUnit.MILLISECONDS.toSeconds(this) % 60
    val millis = this % 1000 / 10

    return if (showMillis) {
        if (hours > 0) {
            String.format(
                Locale.getDefault(),
                "%02d:%02d:%02d.%02d",
                hours,
                minutes,
                seconds,
                millis
            ) // hh:mm:ss.ms
        } else {
            String.format(
                Locale.getDefault(),
                "%02d:%02d.%02d",
                minutes,
                seconds,
                millis
            ) // mm:ss.ms
        }
    } else {
        if (hours > 0) {
            String.format(
                Locale.getDefault(),
                "%02d:%02d:%02d",
                hours,
                minutes,
                seconds
            ) // hh:mm:ss
        } else {
            String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds) // mm:ss
        }
    }
}
