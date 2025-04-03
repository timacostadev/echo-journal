package com.acostim.echojournal.presentation.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.acostim.echojournal.core.presentation.R
import com.acostim.echojournal.domain.model.MoodType
import com.acostim.echojournal.presentation.theme.Mood_Excited_35
import com.acostim.echojournal.presentation.theme.Mood_Neutral_35
import com.acostim.echojournal.presentation.theme.Mood_Peaceful_35
import com.acostim.echojournal.presentation.theme.Mood_Sad_35
import com.acostim.echojournal.presentation.theme.Mood_Stressed_35

data class Mood(
    val type: MoodType,
    @DrawableRes val offImage: Int,
    @DrawableRes val onImage: Int,
    @StringRes val title: Int,
    val color: Color
) {
    fun isSelected(type: MoodType?): Boolean = this.type == type
}

object Moods {
    val STRESSED = Mood(
        type = MoodType.STRESSED,
        offImage = R.drawable.mood_stressed_active_off,
        onImage = R.drawable.mood_stressed_active_on,
        title = R.string.stressed,
        color = Mood_Stressed_35
    )
    val SAD = Mood(
        type = MoodType.SAD,
        offImage = R.drawable.mood_sad_active_off,
        onImage = R.drawable.mood_sad_active_on,
        title = R.string.sad,
        color = Mood_Sad_35
    )
    val NEUTRAL = Mood(
        type = MoodType.NEUTRAL,
        offImage = R.drawable.mood_neutral_active_off,
        onImage = R.drawable.mood_neutral_active_on,
        title = R.string.neutral,
        color = Mood_Neutral_35
    )
    val PEACEFUL = Mood(
        type = MoodType.PEACEFUL,
        offImage = R.drawable.mood_peaceful_active_off,
        onImage = R.drawable.mood_peaceful_active_on,
        title = R.string.peaceful,
        color = Mood_Peaceful_35
    )
    val EXCITED = Mood(
        type = MoodType.EXCITED,
        offImage = R.drawable.mood_excited_off,
        onImage = R.drawable.mood_excited_active_on,
        title = R.string.excited,
        color = Mood_Excited_35
    )

    val allMoods = listOf(STRESSED, SAD, NEUTRAL, PEACEFUL, EXCITED)
}

fun MoodType.toMood(): Mood = when (this) {
    MoodType.STRESSED -> Moods.STRESSED
    MoodType.SAD -> Moods.SAD
    MoodType.NEUTRAL -> Moods.NEUTRAL
    MoodType.PEACEFUL -> Moods.PEACEFUL
    MoodType.EXCITED -> Moods.EXCITED
}