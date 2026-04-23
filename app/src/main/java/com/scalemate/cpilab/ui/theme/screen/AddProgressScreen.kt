package com.scalemate.cpilab.ui.theme.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.scalemate.cpilab.ui.theme.components.AppBackground
import com.scalemate.cpilab.ui.theme.components.Input
import com.scalemate.cpilab.viewmodel.AddProgressViewModel
import com.scalemate.cpilab.viewmodel.Field
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProgressScreen(
    campaignId: Long,
    onBack: () -> Unit,
    viewModel: AddProgressViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(campaignId) {
        viewModel.setCampaign(campaignId)
    }

    LaunchedEffect(state.isSaved) {
        if (state.isSaved) {
            viewModel.consumeSaved()
            onBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update Campaign") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->

        AppBackground()

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Input(
                "Spend",
                state.spend,
                state.errors[Field.SPEND],
                numberMode = true,
                isDecimal = true
            ) {
                viewModel.update { copy(spend = it) }
            }

            Input(
                "Revenue",
                state.revenue,
                state.errors[Field.REVENUE],
                numberMode = true,
                isDecimal = true
            ) {
                viewModel.update { copy(revenue = it) }
            }

            Input(
                "Installs",
                state.installs,
                state.errors[Field.INSTALLS],
                numberMode = true
            ) {
                viewModel.update { copy(installs = it) }
            }

            Input(
                "Conversions",
                state.conversions,
                state.errors[Field.CONVERSIONS],
                numberMode = true
            ) {
                viewModel.update { copy(conversions = it) }
            }

            Button(
                onClick = { viewModel.save() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Update")
            }
        }
    }
}