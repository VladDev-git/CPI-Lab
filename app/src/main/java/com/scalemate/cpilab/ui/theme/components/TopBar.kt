package com.scalemate.cpilab.ui.theme.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    onStats: () -> Unit,
    onSettings: () -> Unit
) {

    TopAppBar(
        title = { Text("CPI Lab") },
        actions = {
            IconButton(onClick = onStats) {
                Icon(Icons.Default.ShowChart, null)
            }
            IconButton(onClick = onSettings) {
                Icon(Icons.Default.Settings, null)
            }
        }
    )
}