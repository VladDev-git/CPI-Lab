package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.scalemate.cpilab.viewmodel.StatsUiState
import ir.ehsannarmani.compose_charts.LineChart
import ir.ehsannarmani.compose_charts.models.DividerProperties
import ir.ehsannarmani.compose_charts.models.GridProperties
import ir.ehsannarmani.compose_charts.models.LabelHelperProperties
import ir.ehsannarmani.compose_charts.models.Line

@Composable
fun MultiChart(state: StatsUiState) {

    if (state.chartSpend.isEmpty()) return

    val textColor = MaterialTheme.colorScheme.onSurface

    val spendLine = Line(
        label = "Spend",
        values = state.chartSpend,
        color = SolidColor(MaterialTheme.colorScheme.primary)
    )

    val revenueLine = Line(
        label = "Revenue",
        values = state.chartRevenue,
        color = SolidColor(MaterialTheme.colorScheme.secondary)
    )

    val profitLine = Line(
        label = "Profit",
        values = state.chartProfit,
        color = SolidColor(MaterialTheme.colorScheme.tertiary)
    )

    Card(
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Text("Performance")

            Spacer(Modifier.height(12.dp))

            LineChart(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),

                data = listOf(spendLine, revenueLine, profitLine),

                labelHelperProperties = LabelHelperProperties(
                    textStyle = TextStyle(
                        color = textColor,
                        fontSize = 12.sp
                    )
                ),

                gridProperties = GridProperties(enabled = true),
                dividerProperties = DividerProperties(enabled = true)
            )
        }
    }
}