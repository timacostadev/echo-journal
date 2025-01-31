package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.ui.theme.Neutral_Variant_50

@Composable
fun ExpandableDropDown(
    modifier: Modifier = Modifier,
    expanded: Boolean = false,
    focusable: Boolean = false,
    topics: List<Topic>,
    newTopicName: String,
    onCreateTopic: () -> Unit,
) {
    AnimatedVisibility(
        visible = expanded,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        Popup(
            onDismissRequest = {
                //TODO
            },
            properties = PopupProperties(focusable = focusable),
        ) {
            LazyColumn(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(10.dp)
                    ),
            ) {
                items(topics) {
                    Row(
                        modifier = Modifier.padding(vertical = 2.dp, horizontal = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "#",
                            style = MaterialTheme.typography.bodySmall.copy(color = Neutral_Variant_50)
                        )
                        Text(it.name)
                    }
                }

                item {
                    Row(
                        modifier = Modifier
                            .padding(vertical = 2.dp, horizontal = 6.dp)
                            .clickable(
                                enabled = true,
                                onClick = {
                                    onCreateTopic()
                                }
                            ),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "+",
                            style = MaterialTheme.typography.bodyLarge.copy(color = Neutral_Variant_50)
                        )
                        Text("Create '$newTopicName'")
                    }
                }
            }
        }
    }
}

