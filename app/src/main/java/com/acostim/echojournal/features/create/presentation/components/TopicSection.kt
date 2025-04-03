package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.domain.model.Topic
import com.acostim.echojournal.presentation.components.ExpandableDropDown
import com.acostim.echojournal.presentation.theme.EchojournalTheme
import com.acostim.echojournal.presentation.theme.Neutral_Variant_80

@Composable
fun TopicSection(
    modifier: Modifier = Modifier,
    topics: List<Topic>,
    newTopicName: String,
    onUpdateTopicName: (String) -> Unit,
    onSelectTopic: (Topic) -> Unit,
    onAddNewTopic: (String) -> Unit,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        TopicTextField(
            topicName = newTopicName,
            onValueChange = {
                onUpdateTopicName(it)
            }
        )

        ExpandableDropDown(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            expanded = newTopicName.isNotBlank(),
            content = {
                topics.forEach {
                    Row(
                        Modifier
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .clickable {
                                onSelectTopic(it)
                            },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "#",
                            style = MaterialTheme.typography.bodySmall.copy(color = Neutral_Variant_80)
                        )
                        Text(it.name)
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                        .clickable {
                            onAddNewTopic(newTopicName)
                        },
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "+",
                        style = MaterialTheme.typography.bodyLarge.copy(color = Neutral_Variant_80)
                    )
                    Text(
                        modifier = Modifier,
                        text = "Create '${newTopicName}'"
                    )
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewTopicSection() {
    EchojournalTheme {
        Surface(Modifier.fillMaxSize()) {
            TopicSection(
                topics = listOf(
                    Topic(name = "hello")
                ),
                newTopicName = "hi",
                onUpdateTopicName = {

                },
                onSelectTopic = {

                },
                onAddNewTopic = {

                }
            )
        }
    }
}