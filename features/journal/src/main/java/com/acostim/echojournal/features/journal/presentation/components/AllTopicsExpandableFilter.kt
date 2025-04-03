package com.acostim.echojournal.features.journal.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.domain.model.Topic
import com.acostim.echojournal.features.journal.domain.SelectableTopic
import com.acostim.echojournal.presentation.components.ExpandableDropDown
import com.acostim.echojournal.presentation.theme.Neutral_Variant_50
import com.acostim.echojournal.presentation.theme.Secondary_95
import com.acostim.echojournal.presentation.theme.Surface_Tint_5

@Composable
fun AllTopicsExpandableFilter(
    expanded: Boolean,
    topics: List<SelectableTopic>,
    onDissmiss: () -> Unit,
    onSelectTopic: (SelectableTopic) -> Unit,
) {
    ExpandableDropDown(
        expanded = expanded,
        onDismiss = onDissmiss,
        content = {
            Column(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                topics.forEach { selectableTopic ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .then(
                                if (selectableTopic.isSelected) Modifier.background(Secondary_95)
                                else Modifier
                            )
                            .clickable {
                                onSelectTopic(selectableTopic)
                            }

                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(4.dp)
                        ) {
                            Text(
                                text = "#",
                                style = MaterialTheme.typography.bodySmall.copy(color = Neutral_Variant_50)
                            )

                            Spacer(Modifier.width(12.dp))

                            Text(
                                modifier = Modifier
                                    .weight(1f),
                                text = selectableTopic.topic.name
                            )

                            if (selectableTopic.isSelected) {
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
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewAllTopicsFilterCard() {
    AllTopicsExpandableFilter(
        expanded = true,
        topics = listOf(
            SelectableTopic(topic = Topic(name = "Technology"), isSelected = false),
            SelectableTopic(topic = Topic(name = "Health"), isSelected = true),
            SelectableTopic(topic = Topic(name = "Finance"), isSelected = false),
            SelectableTopic(topic = Topic(name = "Education"), isSelected = true),
            SelectableTopic(topic = Topic(name = "Science"), isSelected = false),
            SelectableTopic(topic = Topic(name = "Sports"), isSelected = true),
            SelectableTopic(topic = Topic(name = "Entertainment"), isSelected = false)
        ),
        onDissmiss = {},
        onSelectTopic = {}
    )
}
