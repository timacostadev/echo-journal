package com.acostim.echojournal.features

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.acostim.echojournal.R
import com.acostim.echojournal.ui.theme.EchojournalTheme
import com.acostim.echojournal.ui.theme.Neutral_Variant_80
import com.acostim.echojournal.ui.theme.Neutral_Variant_99
import com.acostim.echojournal.ui.theme.Primary_30
import com.acostim.echojournal.ui.theme.Primary_40
import com.acostim.echojournal.ui.theme.Primary_60
import com.acostim.echojournal.ui.theme.Secondary_95

@Composable
fun HomeRoute() {
    Scaffold(
        topBar = {
            EchoTopbar()
        },
        floatingActionButton = {
            EchoFloatingActionButton(onClick = {

            })
        }
    ) { innerPadding ->
        HomeScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        )
    }
}


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    allMoodsFilterSelected: Boolean = false,
) {
    var selected by remember { mutableStateOf(false) }
    Box(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            EchoFilterChip(
                selected = selected,
                label = "All Moods",
                onClick = {
                    selected = !selected
                },
                content = {
                    Box(Modifier.size(100.dp).background(Color.Red))
                }
            )
        }
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.ic_empty),
                contentDescription = null,
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = stringResource(R.string.no_entries),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.start_recording)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EchoTopbar() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Secondary_95
        ),
        title = {
            Text(
                text = stringResource(R.string.tpbar_title),
                fontWeight = FontWeight.Bold
            )
        }
    )
}

@Composable
private fun EchoFilterChip(
    selected: Boolean,
    label: String,
    onClick: () -> Unit,
    content: @Composable () -> Unit,
) {
    Column {
        FilterChip(
            selected = selected,
            onClick = onClick,
            label = {
                Text(label)
            },
            shape = RoundedCornerShape(16.dp),
            trailingIcon = {
                if (selected) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = null
                    )
                }
            },
            border = BorderStroke(
                width = 1.dp,
                color = if (selected) Primary_30 else Neutral_Variant_80
            ),
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = Neutral_Variant_99,
                disabledLabelColor = Secondary_95,
            )
        )

        if (selected) {
            content()
        }
    }
}

@Composable
private fun EchoFloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = CircleShape
    ) {
        Box(
            modifier = Modifier
                .defaultMinSize(
                    minWidth = 56.dp,
                    minHeight = 56.dp
                )
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Primary_60, Primary_40),
                        start = Offset(0f, 0f),
                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                tint = Color.White,
                imageVector = Icons.Default.Add,
                contentDescription = null
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTest() {
    EchojournalTheme {
        HomeScreen(Modifier.fillMaxSize())
    }
}