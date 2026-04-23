package com.scalemate.cpilab.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "metric_snapshots",
    foreignKeys = [
        ForeignKey(
            entity = CampaignEntity::class,
            parentColumns = ["id"],
            childColumns = ["campaignId"],
            onDelete = ForeignKey.Companion.CASCADE
        )
    ],
    indices = [Index("campaignId")]
)
data class MetricSnapshotEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val campaignId: Long,
    val spend: Double,
    val revenue: Double,
    val installs: Int,
    val leads: Int,
    val conversions: Int,
    val recordedAt: Long = System.currentTimeMillis()
)