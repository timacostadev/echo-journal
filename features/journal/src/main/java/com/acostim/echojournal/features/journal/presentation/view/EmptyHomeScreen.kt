package com.acostim.echojournal.features.journal.presentation.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.core.presentation.R
import com.acostim.echojournal.presentation.theme.EchojournalTheme

@Composable
fun EmptyHomeScreen(modifier: Modifier = Modifier) {
    Box(
        modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(R.drawable.ic_empty),
                contentDescription = null,
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = stringResource(R.string.no_entries),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.start_recording),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewEmptyHomeScreen() {
    EchojournalTheme {
        EmptyHomeScreen()
    }
}
