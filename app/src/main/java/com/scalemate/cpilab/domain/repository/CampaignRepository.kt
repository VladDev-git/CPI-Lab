package com.scalemate.cpilab.domain.repository

import com.scalemate.cpilab.domain.model.Campaign
import com.scalemate.cpilab.domain.model.CampaignWithMetrics
import com.scalemate.cpilab.domain.model.MetricSnapshot
import kotlinx.coroutines.flow.Flow

interface CampaignRepository {
    fun observeCampaigns(): Flow<List<CampaignWithMetrics>>
    fun observeFavorites(): Flow<List<Campaign>>
    fun observeCampaign(id: Long): Flow<Campaign?>
    fun observeCampaignCount(): Flow<Int>
    fun observeSnapshots(campaignId: Long): Flow<List<MetricSnapshot>>

    suspend fun addCampaign(campaign: Campaign): Long
    suspend fun updateCampaign(campaign: Campaign)
    suspend fun deleteCampaign(id: Long)
    suspend fun toggleFavorite(id: Long, isFavorite: Boolean)
    suspend fun addSnapshot(snapshot: MetricSnapshot)
}