package com.acostim.echojournal.features.home.presentation.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.acostim.echojournal.core.domain.MoodType

data class SelectableMood(
    val moodType: MoodType,
    @DrawableRes val image: Int,
    @StringRes val text: Int,
    val isSelected: Boolean = false
)