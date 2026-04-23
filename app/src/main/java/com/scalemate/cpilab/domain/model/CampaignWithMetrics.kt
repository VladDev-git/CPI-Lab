package com.scalemate.cpilab.domain.model

data class CampaignWithMetrics(
    val campaign: Campaign,
    val latest: MetricSnapshot?
) {
    val spend: Double
        get() = latest?.spend ?: 0.0

    val revenue: Double
        get() = latest?.revenue ?: 0.0

    val installs: Int
        get() = latest?.installs ?: 0

    val conversions: Int
        get() = latest?.conversions ?: 0

    val cpi: Double
        get() = if (installs > 0) spend / installs else 0.0

    val roas: Double
        get() = if (spend > 0) (revenue / spend) * 100 else 0.0

    val profit: Double
        get() = revenue - spend
}
