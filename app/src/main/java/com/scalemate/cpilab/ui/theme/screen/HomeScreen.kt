package com.scalemate.cpilab.ui.theme.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.scalemate.cpilab.ui.theme.components.AddCampaignButton
import com.scalemate.cpilab.ui.theme.components.AppBackground
import com.scalemate.cpilab.ui.theme.components.CampaignList
import com.scalemate.cpilab.ui.theme.components.ChartSection
import com.scalemate.cpilab.ui.theme.components.KPISection
import com.scalemate.cpilab.ui.theme.components.TopBar
import com.scalemate.cpilab.viewmodel.HomeViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    onAdd: () -> Unit,
    onStats: () -> Unit,
    onSettings: () -> Unit,
    onOpenDetails: (Long) -> Unit,
    viewModel: HomeViewModel = koinViewModel()
) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopBar(onStats, onSettings)
        }
    ) { padding ->

        AppBackground()

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(16.dp)
        ) {

            item { KPISection(state) }
            item { AddCampaignButton(onAdd) }
            item { ChartSection(state) }

            item {
                CampaignList(
                    list = state.campaigns,
                    onClick = onOpenDetails
                )
            }
        }
    }
}