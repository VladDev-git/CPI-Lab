package com.scalemate.cpilab.data.repository

import com.scalemate.cpilab.data.dao.CampaignDao
import com.scalemate.cpilab.data.dao.MetricSnapshotDao
import com.scalemate.cpilab.data.entity.MetricSnapshotEntity
import com.scalemate.cpilab.domain.mapper.toDomain
import com.scalemate.cpilab.domain.mapper.toEntity
import com.scalemate.cpilab.domain.model.Campaign
import com.scalemate.cpilab.domain.model.CampaignWithMetrics
import com.scalemate.cpilab.domain.model.MetricSnapshot
import com.scalemate.cpilab.domain.repository.CampaignRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class CampaignRepositoryImpl(
    private val campaignDao: CampaignDao,
    private val metricSnapshotDao: MetricSnapshotDao
) : CampaignRepository {

    override fun observeCampaigns(): Flow<List<CampaignWithMetrics>> {
        return combine(
            campaignDao.observeAll(),
            metricSnapshotDao.observeAll()
        ) { campaigns, snapshots ->

            campaigns.map { campaign ->

                val latest = snapshots
                    .filter { it.campaignId == campaign.id }
                    .maxByOrNull { it.recordedAt }

                CampaignWithMetrics(
                    campaign = campaign.toDomain(),
                    latest = latest?.toDomain()
                )
            }
        }
    }

    override fun observeFavorites(): Flow<List<Campaign>> =
        campaignDao.observeFavorites().map { list -> list.map { it.toDomain() } }

    override fun observeCampaign(id: Long): Flow<Campaign?> =
        campaignDao.observeById(id).map { it?.toDomain() }

    override fun observeCampaignCount(): Flow<Int> = campaignDao.observeCount()

    override fun observeSnapshots(campaignId: Long): Flow<List<MetricSnapshot>> =
        metricSnapshotDao.observeByCampaignId(campaignId)
            .map { list -> list.map { it.toDomain() } }

    override suspend fun addCampaign(campaign: Campaign): Long {
        return campaignDao.insert(campaign.toEntity())
    }

    override suspend fun updateCampaign(campaign: Campaign) {
        campaignDao.update(
            campaign.copy(updatedAt = System.currentTimeMillis()).toEntity()
        )
    }

    override suspend fun deleteCampaign(id: Long) {
        campaignDao.deleteById(id)
        metricSnapshotDao.deleteByCampaignId(id)
    }

    override suspend fun toggleFavorite(id: Long, isFavorite: Boolean) {
        campaignDao.updateFavorite(
            id = id,
            isFavorite = isFavorite,
            updatedAt = System.currentTimeMillis()
        )
    }

    override suspend fun addSnapshot(snapshot: MetricSnapshot) {
        metricSnapshotDao.insert(
            MetricSnapshotEntity(
                id = snapshot.id,
                campaignId = snapshot.campaignId,
                spend = snapshot.spend,
                revenue = snapshot.revenue,
                installs = snapshot.installs,
                leads = snapshot.leads,
                conversions = snapshot.conversions,
                recordedAt = snapshot.recordedAt
            )
        )
    }
}