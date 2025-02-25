package com.acostim.echojournal.features.home.presentation.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.ui.components.ExpandableDropDown

data class Mood(
    @DrawableRes val image: Int,
    val text: String,
)

private val moods =
    listOf(
        Mood(R.drawable.mood_excited_active_on, "Excited"),
        Mood(R.drawable.mood_peaceful_active_on, "Peaceful"),
        Mood(R.drawable.mood_neutral_active_on, "Neutral"),
        Mood(R.drawable.mood_sad_active_on, "Sad"),
        Mood(R.drawable.mood_stressed_active_on, "Stressed"),
    )

@Composable
fun AllMoodsExpandableFilter(
    expanded: Boolean,
) {
    ExpandableDropDown(
        expanded = expanded,
        content = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                moods.forEach { mood ->
                    MoodItem(mood.image, mood.text)
                }
            }

        }
    )
}

@Composable
fun MoodItem(
    @DrawableRes image: Int,
    text: String,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = null,
        )

        Text(text)
    }
}
