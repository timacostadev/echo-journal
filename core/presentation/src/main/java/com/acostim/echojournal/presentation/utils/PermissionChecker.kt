package com.acostim.echojournal.presentation.utils

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

fun checkAndRequestPermission(
    context: Context,
    permission: String,
    onGranted: () -> Unit,
    onDenied: () -> Unit
) {
    if (ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED) {
        onGranted()
    } else {
        onDenied()
    }
}