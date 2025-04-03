package com.acostim.echojournal.features.journal.domain

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.acostim.echojournal.domain.model.MoodType

data class SelectableMood(
    val moodType: MoodType,
    @DrawableRes val image: Int,
    @StringRes val text: Int,
    val isSelected: Boolean = false
)