package com.acostim.echojournal.features.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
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

@Composable
fun AllMoodsFilterCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MoodItem(
                R.drawable.mood_excited_active_on,
                "Excited"
            )

            MoodItem(
                R.drawable.mood_peaceful_active_on,
                "Peaceful"
            )

            MoodItem(
                R.drawable.mood_neutral_active_on,
                "Neutral"
            )

            MoodItem(
                R.drawable.mood_sad_active_on,
                "Sad"
            )

            MoodItem(
                R.drawable.mood_stressed_active_on,
                "Stressed"
            )
        }
    }
}

@Composable
fun MoodItem(@DrawableRes image: Int, text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = null
        )

        Text(text)
    }
}