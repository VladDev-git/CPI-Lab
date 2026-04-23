package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.scalemate.cpilab.domain.model.MetricSnapshot
import ir.ehsannarmani.compose_charts.LineChart
import ir.ehsannarmani.compose_charts.models.DividerProperties
import ir.ehsannarmani.compose_charts.models.GridProperties
import ir.ehsannarmani.compose_charts.models.LabelHelperProperties
import ir.ehsannarmani.compose_charts.models.LabelProperties
import ir.ehsannarmani.compose_charts.models.Line

@Composable
fun SnapshotChart(list: List<MetricSnapshot>) {

    if (list.isEmpty()) return

    val textColor = MaterialTheme.colorScheme.onSurface
    val primary = MaterialTheme.colorScheme.primary

    val spendLine = Line(
        label = "Spend",
        values = list.map { it.spend },
        color = SolidColor(primary)
    )

    val revenueLine = Line(
        label = "Revenue",
        values = list.map { it.revenue },
        color = SolidColor(MaterialTheme.colorScheme.secondary)
    )

    val profitLine = Line(
        label = "Profit",
        values = list.map { it.revenue - it.spend },
        color = SolidColor(MaterialTheme.colorScheme.tertiary)
    )

    Card {
        Column(Modifier.padding(16.dp)) {

            Text("History")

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

                labelProperties = LabelProperties(enabled = true),
                gridProperties = GridProperties(enabled = true),
                dividerProperties = DividerProperties(enabled = true)
            )
        }
    }
}