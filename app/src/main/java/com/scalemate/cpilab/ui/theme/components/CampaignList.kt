package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.scalemate.cpilab.domain.model.CampaignWithMetrics

@Composable
fun CampaignList(
    list: List<CampaignWithMetrics>,
    onClick: (Long) -> Unit,
) {

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Text("Campaigns", style = MaterialTheme.typography.titleLarge)

        list.forEach {
            CampaignItem(
                c = it,
                onClick = { onClick(it.campaign.id) }
            )
        }
    }
}