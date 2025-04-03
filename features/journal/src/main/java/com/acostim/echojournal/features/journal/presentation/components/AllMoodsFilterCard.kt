package com.acostim.echojournal.features.journal.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.presentation.components.ExpandableDropDown
import com.acostim.echojournal.presentation.model.Mood
import com.acostim.echojournal.presentation.model.Moods
import com.acostim.echojournal.presentation.theme.Secondary_95
import com.acostim.echojournal.presentation.theme.Surface_Tint_5

@Composable
fun AllMoodsExpandableFilter(
    expanded: Boolean,
    onDissmiss: () -> Unit,
    selectedMoods: List<Mood>,
    onSelectMood: (Mood) -> Unit,
) {
    ExpandableDropDown(
        expanded = expanded,
        onDismiss = onDissmiss,
        content = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Moods.allMoods.forEach { mood ->
                    MoodItem(mood, selectedMoods, onSelectMood)
                }
            }

        }
    )
}

@Composable
fun MoodItem(
    mood: Mood,
    selectedMoods: List<Mood>,
    onSelectMood: (Mood) -> Unit
) {
    val isSelected = selectedMoods.contains(mood)
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .then(
                if (isSelected) Modifier.background(Secondary_95)
                else Modifier.background(Color.Transparent)
            )
            .clickable { onSelectMood(mood) }
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(mood.onImage),
                contentDescription = null
            )

            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(mood.title)
            )

            if (isSelected) {
                Icon(
                    modifier = Modifier.size(12.dp),
                    imageVector = androidx.compose.material.icons.Icons.Default.Check,
                    contentDescription = null,
                    tint = Surface_Tint_5
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewAllMoodFilterCard() {
    AllMoodsExpandableFilter(
        expanded = true,
        selectedMoods = listOf(
            Moods.SAD,
            Moods.PEACEFUL
        ),
        onDissmiss = {},
        onSelectMood = {}
    )
}