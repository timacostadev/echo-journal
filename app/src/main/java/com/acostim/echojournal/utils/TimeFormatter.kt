package com.acostim.echojournal.utils

import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Date
import java.util.Locale

fun Long.toDate(): Date = Date(this)

fun Long.toHourFormat(): String {
    val date = this.toDate()
    val format = SimpleDateFormat("HH:mm", Locale.getDefault())
    return format.format(date)
}