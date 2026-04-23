package com.scalemate.cpilab.domain.model

data class MetricSnapshot(
    val id: Long,
    val campaignId: Long,
    val spend: Double,
    val revenue: Double,
    val installs: Int,
    val leads: Int,
    val conversions: Int,
    val recordedAt: Long
)