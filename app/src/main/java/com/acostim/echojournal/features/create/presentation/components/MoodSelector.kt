package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.features.create.presentation.state.SelectableMood
import com.acostim.echojournal.ui.components.EchoModalBottomSheet
import com.acostim.echojournal.ui.components.SaveButton
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.PrimaryGradient
import com.acostim.echojournal.ui.theme.Primary_30
import com.acostim.echojournal.ui.theme.Primary_90

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodSelector(
    sheetState: SheetState = rememberModalBottomSheetState(),
) {
    EchoModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {

        }
    ) {
        MoodSelectorContent(
            availableMoods = listOf(
                SelectableMood(
                    offImage = R.drawable.mood_excited_off,
                    onImage = R.drawable.mood_excited_active_on,
                    title = "Excited",
                    isSelected = false
                )
            ),
            onMoodSelected = {

            }
        )
    }
}


@Composable
private fun MoodSelectorContent(
    availableMoods: List<SelectableMood>,
    onMoodSelected: (SelectableMood) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.how_are_you_doing),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            availableMoods.forEach { mood ->
                IconButton(onClick = {
                    onMoodSelected(mood)
                }) {
                    Image(
                        painter = if (mood.isSelected) painterResource(mood.onImage) else painterResource(
                            mood.offImage
                        ),
                        contentDescription = null
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Primary_90,
                    contentColor = Primary_30
                ),
                onClick = {

            }) {
                Text("Cancel")
            }

            SaveButton(
                modifier = Modifier.weight(1f),
                enabled = true,
                onClick = {},
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewMoodSelector() {
    EchojournalTheme {
        Surface {
            MoodSelectorContent(
                availableMoods = listOf(
                    SelectableMood(
                        offImage = R.drawable.mood_stressed_active_off,
                        onImage = R.drawable.mood_stressed_active_on,
                        title = "Excited",
                        isSelected = false
                    ),
                    SelectableMood(
                        offImage = R.drawable.mood_sad_active_off,
                        onImage = R.drawable.mood_sad_active_on,
                        title = "Excited",
                        isSelected = false
                    ),
                    SelectableMood(
                        offImage = R.drawable.mood_neutral_active_off,
                        onImage = R.drawable.mood_neutral_active_on,
                        title = "Excited",
                        isSelected = false
                    ),
                    SelectableMood(
                        offImage = R.drawable.mood_peaceful_active_off,
                        onImage = R.drawable.mood_peaceful_active_on,
                        title = "Excited",
                        isSelected = false
                    ),
                    SelectableMood(
                        offImage = R.drawable.mood_excited_off,
                        onImage = R.drawable.mood_excited_active_on,
                        title = "Excited",
                        isSelected = false
                    )
                ),
                onMoodSelected = {

                }
            )
        }
    }
}