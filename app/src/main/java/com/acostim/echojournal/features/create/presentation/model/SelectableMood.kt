package com.acostim.echojournal.features.create.presentation.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.acostim.echojournal.core.domain.MoodType

data class SelectableMood(
    val type: MoodType,
    @DrawableRes val offImage: Int,
    @DrawableRes val onImage: Int,
    @StringRes val title: Int,
) {
    fun isSelected(type: MoodType?): Boolean = this.type == type
}