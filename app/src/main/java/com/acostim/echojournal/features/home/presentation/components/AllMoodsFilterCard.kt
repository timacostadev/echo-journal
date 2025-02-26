package com.acostim.echojournal.features.home.presentation.components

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
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.features.home.presentation.model.SelectableMood
import com.acostim.echojournal.ui.components.ExpandableDropDown
import com.acostim.echojournal.ui.theme.Secondary_95
import com.acostim.echojournal.ui.theme.Surface_Tint_5

@Composable
fun AllMoodsExpandableFilter(
    expanded: Boolean,
    selectableMoods: List<SelectableMood>,
    onDissmiss: () -> Unit,
    onSelectMood: (SelectableMood) -> Unit,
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
                selectableMoods.forEach { mood ->
                    MoodItem(mood, onSelectMood)
                }
            }

        }
    )
}

@Composable
fun MoodItem(
    selectableMood: SelectableMood,
    onSelectMood: (SelectableMood) -> Unit // 🔹 Clickable event
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .then(
                if (selectableMood.isSelected) Modifier.background(Secondary_95)
                else Modifier.background(Color.Transparent)
            )
            .clickable { onSelectMood(selectableMood) }
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(selectableMood.image),
                contentDescription = null
            )

            Text(
                modifier = Modifier.weight(1f),
                text = stringResource(selectableMood.text)
            )

            if (selectableMood.isSelected) {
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
        selectableMoods = listOf(
            SelectableMood(MoodType.EXCITED, R.drawable.mood_excited_active_on, R.string.excited, true),
            SelectableMood(MoodType.PEACEFUL, R.drawable.mood_peaceful_active_on, R.string.peaceful),
            SelectableMood(MoodType.NEUTRAL, R.drawable.mood_neutral_active_on, R.string.neutral),
            SelectableMood(MoodType.SAD, R.drawable.mood_sad_active_on, R.string.sad),
            SelectableMood(MoodType.STRESSED, R.drawable.mood_stressed_active_on, R.string.stressed)
        ),
        onDissmiss = {},
        onSelectMood = {}
    )
}