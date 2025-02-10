package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.features.create.presentation.state.CreateAction
import com.acostim.echojournal.features.create.presentation.state.SelectableMood
import com.acostim.echojournal.ui.theme.Neutral_Variant_80
import com.acostim.echojournal.ui.theme.Primary_90

@Composable
fun AddMoodSection(
    modifier: Modifier = Modifier,
    title: String,
    selectedMood: SelectableMood?,
    onMoodSelection: () -> Unit,
    onUpdateTitle: (String) -> Unit,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        IconButton(
            onClick = {
                onMoodSelection()
            }) {
            if (selectedMood != null) {
                Image(
                    painter = painterResource(selectedMood.onImage),
                    contentDescription = null
                )
            } else {
                Icon(
                    modifier =
                    Modifier.size(48.dp)
                        .clip(CircleShape)
                        .background(Primary_90),
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = Neutral_Variant_80,
                )
        }

        }

        BasicTextField(
            value = title,
            onValueChange = {
                onUpdateTitle(it)
            },
            textStyle = MaterialTheme.typography.headlineLarge,
            decorationBox = { innerBox ->
                Box(
                    modifier = Modifier.weight(1f),
                ) {
                    if (title.isBlank()) {
                        Text(
                            text = stringResource(id = R.string.add_title),
                            style = MaterialTheme.typography.headlineLarge,
                            color = Neutral_Variant_80,
                            maxLines = 1,
                        )
                    }
                    innerBox()
                }
            },
        )
    }
}

@Preview
@Composable
private fun PreviewAddTitleTextField() {
    Surface {
        AddMoodSection(
            title = "Sad day",
            selectedMood = null,
            onUpdateTitle = {

            },
            onMoodSelection = {
                
            }
        )
    }
}

@Preview
@Composable
private fun PreviewAddTitleTextFieldWithMood() {
    Surface {
        AddMoodSection(
            title = "Sad day",
            selectedMood = SelectableMood(
                type = MoodType.SAD,
                offImage = R.drawable.mood_sad_active_off,
                onImage = R.drawable.mood_sad_active_on,
                title = R.string.sad,
            ),
            onUpdateTitle = {

            },
            onMoodSelection = {

            }
        )
    }
}