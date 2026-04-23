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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.scalemate.cpilab.data.SettingsHolder
import com.scalemate.cpilab.domain.model.CampaignWithMetrics
import com.scalemate.cpilab.utils.formatCurrency
import org.koin.compose.koinInject

@Composable
fun TopCampaigns(
    list: List<CampaignWithMetrics>,
    settingsHolder: SettingsHolder = koinInject()
) {

    val currency by settingsHolder.currencyFlow
        .collectAsStateWithLifecycle(initialValue = "USD")

    val primary = MaterialTheme.colorScheme.primary

    val sorted = list.sortedByDescending { it.profit }.take(5)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Text(
            "Top Campaigns",
            style = MaterialTheme.typography.titleLarge
        )

        sorted.forEachIndexed { index, c ->

            val profitColor = if (c.profit > 0)
                Color(0xFF00E676)
            else
                MaterialTheme.colorScheme.error

            val gradient = Brush.linearGradient(
                colors = listOf(
                    primary.copy(alpha = 0.2f),
                    Color.Transparent
                )
            )

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
                ),
                border = BorderStroke(
                    1.dp,
                    primary.copy(alpha = 0.15f)
                ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                Box(
                    modifier = Modifier
                        .background(gradient)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(
                                text = "#${index + 1}  ${c.campaign.name}",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "${c.campaign.source} • ${c.campaign.geo}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.End
                        ) {

                            Text(
                                text = "Profit",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Text(
                                text = c.profit.formatCurrency(currency),
                                style = MaterialTheme.typography.titleMedium,
                                color = profitColor
                            )
                        }
                    }
                }
            }
        }
    }
}