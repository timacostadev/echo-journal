package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.presentation.theme.Neutral_Variant_80

@Composable
fun DescriptionTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
) {

    Row(modifier = modifier) {
        Icon(
            modifier = Modifier.size(16.dp),
            imageVector = Icons.Default.Create,
            tint = Neutral_Variant_80,
            contentDescription = null
        )

        Spacer(Modifier.width(8.dp))

        BasicTextField(
            modifier = Modifier.fillMaxWidth(),
            value = value,
            onValueChange = {
                onValueChange(it)
            },
            decorationBox = { innerTextField ->
                if (value.isBlank()) {
                    Box(
                        Modifier
                            .weight(1f)
                    ) {
                        Text(
                            text = "Description",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Neutral_Variant_80,
                        )
                    }
                }

                innerTextField()
            }
        )
    }
}