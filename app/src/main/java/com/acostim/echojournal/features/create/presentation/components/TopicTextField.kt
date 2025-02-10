package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.acostim.echojournal.R
import com.acostim.echojournal.ui.theme.Neutral_Variant_80
import com.acostim.echojournal.ui.theme.Secondary_70

@Composable
fun TopicTextField(
    modifier: Modifier = Modifier,
    topicName: String,
    onValueChange: (String) -> Unit,
) {
    var isFocused by remember { mutableStateOf(false) }

    BasicTextField(
        modifier = modifier.onFocusChanged { focusState ->
            isFocused = focusState.isFocused
        },
        value = topicName,
        onValueChange = {
            onValueChange(it)
        },
        textStyle = MaterialTheme.typography.headlineSmall,
        decorationBox = { innerBox ->
            Row {
                if (topicName.isEmpty() && !isFocused) {
                    Text(
                        text = stringResource(R.string.topic),
                        style = MaterialTheme.typography.headlineSmall,
                        color = Neutral_Variant_80,
                        maxLines = 1,
                    )
                }
                innerBox()
            }
        },
    )
}

@Preview
@Composable
private fun PreviewTopicTextField() {
    Surface {
        TopicTextField(topicName = "hello") { }
    }
}