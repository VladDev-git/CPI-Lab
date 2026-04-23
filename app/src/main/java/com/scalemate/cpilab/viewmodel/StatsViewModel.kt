package com.scalemate.cpilab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.scalemate.cpilab.domain.model.CampaignWithMetrics
import com.scalemate.cpilab.domain.repository.CampaignRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class StatsUiState(
    val campaigns: List<CampaignWithMetrics> = emptyList(),
    val totalSpend: Double = 0.0,
    val totalRevenue: Double = 0.0,
    val profit: Double = 0.0,
    val roas: Double = 0.0,
    val chartSpend: List<Double> = emptyList(),
    val chartRevenue: List<Double> = emptyList(),
    val chartProfit: List<Double> = emptyList()
)

class StatsViewModel(
    private val repo: CampaignRepository
) : ViewModel() {

    val uiState: StateFlow<StatsUiState> =
        repo.observeCampaigns()
            .map { list ->

                val totalSpend = list.sumOf { it.spend }
                val totalRevenue = list.sumOf { it.revenue }

                StatsUiState(
                    campaigns = list,

                    totalSpend = totalSpend,
                    totalRevenue = totalRevenue,
                    profit = totalRevenue - totalSpend,
                    roas = if (totalSpend > 0)
                        (totalRevenue / totalSpend) * 100 else 0.0,

                    chartSpend = list.map { it.spend },
                    chartRevenue = list.map { it.revenue },
                    chartProfit = list.map { it.profit }
                )
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                StatsUiState()
            )
}