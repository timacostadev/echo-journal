package com.acostim.echojournal.features.create.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.acostim.echojournal.presentation.theme.EchojournalTheme

@Composable
fun ExitDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    Dialog(
        properties = DialogProperties(dismissOnClickOutside = false),
        onDismissRequest = {
            onDismiss()
        }
    ) {
        Box(
            Modifier.background(Color.White)
        ) {
            Column(
                Modifier.padding(16.dp)
            ) {
                Text("If you close this screen you will exit the process and the record will be lost. Are you sure you want to exit?")

                Row(Modifier.align(Alignment.End)) {
                    TextButton(
                        onClick = {
                            onConfirm()
                        }
                    ) {
                        Text("Yes")
                    }

                    TextButton(
                        onClick = {
                            onDismiss()
                        }
                    ) {
                        Text("No")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewExitDialog() {
    EchojournalTheme {
        ExitDialog(
            onDismiss = {

            },
            onConfirm = {

            }
        )
    }
}