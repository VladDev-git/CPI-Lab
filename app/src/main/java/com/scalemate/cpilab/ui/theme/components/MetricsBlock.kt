package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.scalemate.cpilab.domain.model.Campaign
import com.scalemate.cpilab.domain.model.MetricSnapshot

@Composable
fun MetricsBlock(
    campaign: Campaign,
    snapshots: List<MetricSnapshot>
) {

    val latest = snapshots.maxByOrNull { it.recordedAt }

    val spend = latest?.spend ?: 0.0
    val revenue = latest?.revenue ?: 0.0
    val installs = latest?.installs ?: 0
    val conversions = latest?.conversions ?: 0

    val cpi = if (installs > 0) spend / installs else 0.0
    val roas = if (spend > 0.0) (revenue / spend) * 100.0 else 0.0
    val profit = revenue - spend

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KPI("Spend", spend)
            KPI("Revenue", revenue)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KPI("Profit", profit)
            KPI("ROAS %", roas)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KPI("CPI", cpi)
            KPI("Conversions", conversions.toDouble())
        }

        val primary = MaterialTheme.colorScheme.primary

        val gradient = Brush.linearGradient(
            colors = listOf(
                primary.copy(alpha = 0.25f),
                Color.Transparent
            )
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
            ),
            border = BorderStroke(
                1.dp,
                primary.copy(alpha = 0.2f)
            ),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {

            Box(
                modifier = Modifier
                    .background(gradient)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    Text(
                        text = campaign.name,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        InfoChip(
                            label = "Source",
                            value = campaign.source.ifBlank { "-" }
                        )

                        InfoChip(
                            label = "Geo",
                            value = campaign.geo.ifBlank { "-" }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoChip(
    label: String,
    value: String
) {
    Column(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}