package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
fun CampaignItem(
    c: CampaignWithMetrics,
    onClick: () -> Unit,
    settingsHolder: SettingsHolder = koinInject()
) {

    val currency by settingsHolder.currencyFlow
        .collectAsStateWithLifecycle(initialValue = "USD")

    val primary = MaterialTheme.colorScheme.primary
    val profitColor = if (c.profit > 0)
        Color(0xFF00E676)
    else
        MaterialTheme.colorScheme.error

    val gradient = Brush.linearGradient(
        colors = listOf(
            primary.copy(alpha = 0.25f),
            Color.Transparent
        )
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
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
                Modifier.padding(16.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column {
                        Text(
                            text = c.campaign.name,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "${c.campaign.source} • ${c.campaign.geo}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Box(
                        modifier = Modifier
                            .background(
                                primary.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("${c.roas.toInt()}%")
                    }
                }

                Spacer(Modifier.height(12.dp))

                // 🔥 KPI ROW
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Column {
                        Text("CPI", style = MaterialTheme.typography.bodySmall)
                        Text(c.cpi.formatCurrency(currency))
                    }

                    Column {
                        Text("Spend", style = MaterialTheme.typography.bodySmall)
                        Text(c.spend.formatCurrency(currency))
                    }

                    Column {
                        Text("Profit", style = MaterialTheme.typography.bodySmall)
                        Text(
                            c.profit.formatCurrency(currency),
                            color = profitColor
                        )
                    }
                }
            }
        }
    }
}