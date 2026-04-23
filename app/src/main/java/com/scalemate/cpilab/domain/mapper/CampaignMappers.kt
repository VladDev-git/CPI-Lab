package com.scalemate.cpilab.domain.mapper

import com.scalemate.cpilab.data.entity.CampaignEntity
import com.scalemate.cpilab.data.entity.MetricSnapshotEntity
import com.scalemate.cpilab.domain.model.Campaign
import com.scalemate.cpilab.domain.model.MetricSnapshot

fun CampaignEntity.toDomain(): Campaign {
    return Campaign(
        id = id,
        name = name,
        source = source,
        geo = geo,
        isFavorite = isFavorite,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Campaign.toEntity(): CampaignEntity {
    return CampaignEntity(
        id = id,
        name = name,
        source = source,
        geo = geo,
        isFavorite = isFavorite,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun MetricSnapshotEntity.toDomain(): MetricSnapshot {
    return MetricSnapshot(
        id = id,
        campaignId = campaignId,
        spend = spend,
        revenue = revenue,
        installs = installs,
        leads = leads,
        conversions = conversions,
        recordedAt = recordedAt
    )
}

fun MetricSnapshot.toEntity(): MetricSnapshotEntity {
    return MetricSnapshotEntity(
        id = id,
        campaignId = campaignId,
        spend = spend,
        revenue = revenue,
        installs = installs,
        leads = leads,
        conversions = conversions,
        recordedAt = recordedAt
    )
}