package com.scalemate.cpilab.ui.theme.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.scalemate.cpilab.ui.theme.components.AppBackground
import com.scalemate.cpilab.ui.theme.components.MetricsBlock
import com.scalemate.cpilab.ui.theme.components.SnapshotChart
import com.scalemate.cpilab.viewmodel.CampaignDetailsViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampaignDetailsScreen(
    id: Long,
    onBack: () -> Unit,
    onDeletedGoHome: () -> Unit,
    onAddProgress: (Long) -> Unit,
    onEdit: (Long) -> Unit,
    viewModel: CampaignDetailsViewModel = koinViewModel()
) {

    LaunchedEffect(id) {
        viewModel.load(id)
    }

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(state.isDeleted) {
        if (state.isDeleted) {
            viewModel.consumeDeleted()
            onDeletedGoHome()
        }
    }

    val campaign = state.campaign ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(campaign.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { onEdit(campaign.id) }) {
                        Icon(Icons.Default.Edit, null)
                    }

                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, null)
                    }
                }
            )
        }
    ) { padding ->

        AppBackground()

        if (showDeleteDialog) {

            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },

                title = {
                    Text("Delete Campaign")
                },

                text = {
                    Text("Are you sure you want to delete this campaign?")
                },

                confirmButton = {
                    TextButton(
                        onClick = {
                            showDeleteDialog = false
                            viewModel.delete()
                        }
                    ) {
                        Text(
                            "Delete",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },

                dismissButton = {
                    TextButton(
                        onClick = {
                            showDeleteDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                MetricsBlock(campaign, state.snapshots)
            }

            item {
                Button(
                    onClick = { onAddProgress(campaign.id) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("New Data")
                }
            }

            item {
                SnapshotChart(state.snapshots)
            }
        }
    }
}