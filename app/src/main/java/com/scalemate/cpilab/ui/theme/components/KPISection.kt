package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.scalemate.cpilab.data.SettingsHolder
import com.scalemate.cpilab.utils.format
import com.scalemate.cpilab.utils.formatCurrency
import com.scalemate.cpilab.viewmodel.HomeUiState
import org.koin.compose.koinInject

@Composable
fun KPISection(
    state: HomeUiState
) {

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            KPI("Spend", state.totalSpend)
            KPI("Revenue", state.totalRevenue)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            KPI("Profit", state.profit)
            KPI("ROAS %", state.roas)
        }

        KPI("Avg CPI", state.avgCpi)
    }
}

@Composable
fun KPI(
    title: String,
    value: Double,
    settingsHolder: SettingsHolder = koinInject()
) {

    val currency by settingsHolder.currencyFlow
        .collectAsStateWithLifecycle(initialValue = "USD")

    val formatted = when (title) {
        "ROAS %" -> "${value.format()}%"
        else -> value.formatCurrency(currency)
    }

    val primary = MaterialTheme.colorScheme.primary

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = primary.copy(alpha = 0.15f)
        ),
        border = BorderStroke(
            width = 1.dp,
            color = primary.copy(alpha = 0.3f)
        )
    ) {
        Column(
            Modifier.padding(16.dp)
        ) {

            Text(
                title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(4.dp))

            Text(
                formatted,
                style = MaterialTheme.typography.titleLarge,
                color = primary
            )
        }
    }
}