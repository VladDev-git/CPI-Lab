package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.scalemate.cpilab.viewmodel.StatsUiState

@Composable
fun StatsKPI(state: StatsUiState) {

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KPI("Spend", state.totalSpend)
            KPI("Revenue", state.totalRevenue)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KPI("Profit", state.profit)
            KPI("ROAS %", state.roas)
        }
    }
}