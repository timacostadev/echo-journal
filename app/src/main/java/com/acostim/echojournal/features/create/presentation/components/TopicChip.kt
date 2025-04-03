package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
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
import com.acostim.echojournal.presentation.theme.Neutral_Variant_50
import com.acostim.echojournal.presentation.theme.Neutral_Variant_90

@Composable
fun TopicChip(
    topic: Topic,
    onRemove: (Topic) -> Unit
) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(
                Neutral_Variant_90
            )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "#",
                style = MaterialTheme.typography.bodySmall.copy(color = Neutral_Variant_50)
            )

            Spacer(Modifier.width(4.dp))

            Text(
                modifier = Modifier.padding(
                    vertical = 6.dp,
                ),
                text = topic.name,
                style = MaterialTheme.typography.bodySmall
            )

            Icon(
                modifier = Modifier
                    .size(14.dp)
                    .clickable(
                        enabled = true,
                        onClick = {
                            onRemove(topic)
                        }
                    ),
                imageVector = Icons.Default.Close,
                contentDescription = null,
                tint = Neutral_Variant_50
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewTopicChip() {
    TopicChip(topic = Topic(name = "Hello")) { }
}