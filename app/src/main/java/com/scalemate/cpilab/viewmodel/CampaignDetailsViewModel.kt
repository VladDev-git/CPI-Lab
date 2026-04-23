package com.scalemate.cpilab.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.scalemate.cpilab.domain.model.Campaign
import com.scalemate.cpilab.domain.model.MetricSnapshot
import com.scalemate.cpilab.domain.repository.CampaignRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DetailsUiState(
    val campaign: Campaign? = null,
    val snapshots: List<MetricSnapshot> = emptyList(),
    val isDeleted: Boolean = false
)

class CampaignDetailsViewModel(
    private val repo: CampaignRepository
) : ViewModel() {

    private val campaignId = MutableStateFlow<Long?>(null)
    private val deleted = MutableStateFlow(false)

    fun load(id: Long) {
        campaignId.value = id
    }

    val uiState: StateFlow<DetailsUiState> =
        campaignId
            .filterNotNull()
            .flatMapLatest { id ->
                combine(
                    repo.observeCampaign(id),
                    repo.observeSnapshots(id),
                    deleted
                ) { campaign, snapshots, isDeleted ->
                    DetailsUiState(
                        campaign = campaign,
                        snapshots = snapshots,
                        isDeleted = isDeleted
                    )
                }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                DetailsUiState()
            )

    fun delete() {
        val id = campaignId.value ?: return

        viewModelScope.launch {
            repo.deleteCampaign(id)
            deleted.value = true
        }
    }

    fun consumeDeleted() {
        deleted.value = false
    }
}