package com.scalemate.cpilab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.scalemate.cpilab.domain.model.CampaignWithMetrics
import com.scalemate.cpilab.domain.repository.CampaignRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val campaigns: List<CampaignWithMetrics> = emptyList(),
    val totalSpend: Double = 0.0,
    val totalRevenue: Double = 0.0,
    val profit: Double = 0.0,
    val avgCpi: Double = 0.0,
    val roas: Double = 0.0
)

class HomeViewModel(
    repo: CampaignRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> =
        repo.observeCampaigns()
            .map { list ->

                val totalSpend = list.sumOf { it.spend }
                val totalRevenue = list.sumOf { it.revenue }
                val totalInstalls = list.sumOf { it.installs }

                HomeUiState(
                    campaigns = list,

                    totalSpend = totalSpend,
                    totalRevenue = totalRevenue,

                    profit = totalRevenue - totalSpend,

                    avgCpi = if (totalInstalls > 0)
                        totalSpend / totalInstalls
                    else 0.0,

                    roas = if (totalSpend > 0)
                        (totalRevenue / totalSpend) * 100
                    else 0.0
                )
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                HomeUiState()
            )
}
