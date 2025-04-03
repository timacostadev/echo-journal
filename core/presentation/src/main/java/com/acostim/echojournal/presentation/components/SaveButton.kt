package com.acostim.echojournal.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.presentation.theme.PrimaryGradient

@Composable
fun SaveButton(
    modifier: Modifier = Modifier,
    withIcon: Boolean = false,
    enabled: Boolean = true,
    saveBtnText: String,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val brush = if (isPressed) {
        PrimaryGradient
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color(0xFF578CFF),
                Color(0xFF1F70F5)
            )
        )
    }

    val disabledModifier = Modifier
        .background(
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = RoundedCornerShape(100.dp),
        )
    val enabledModifier = Modifier
        .background(
            brush = brush,
            shape = RoundedCornerShape(100.dp),
        )

    val color = if (enabled) Color.White else MaterialTheme.colorScheme.outline

    Box(
        modifier
            .then(if (enabled) enabledModifier else disabledModifier)
            .padding(vertical = 8.dp)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = true,
                onClick = {
                    onClick()
                }
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (enabled && withIcon) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null, tint = color
                )
            }

            Spacer(Modifier.width(10.dp))

            Text(
                color = color,
                text = saveBtnText,
            )
        }
    }
}

@Preview
@Composable
private fun PreviewGradientButton() {
    SaveButton(
        enabled = true,
        saveBtnText = "Confirm",
        onClick = {

        }
    )
}