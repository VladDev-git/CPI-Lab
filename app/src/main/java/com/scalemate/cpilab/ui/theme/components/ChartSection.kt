package com.scalemate.cpilab.ui.theme.components

import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.scalemate.cpilab.viewmodel.HomeUiState
import ir.ehsannarmani.compose_charts.LineChart
import ir.ehsannarmani.compose_charts.models.DividerProperties
import ir.ehsannarmani.compose_charts.models.GridProperties
import ir.ehsannarmani.compose_charts.models.HorizontalIndicatorProperties
import ir.ehsannarmani.compose_charts.models.LabelHelperProperties
import ir.ehsannarmani.compose_charts.models.LabelProperties
import ir.ehsannarmani.compose_charts.models.Line
import ir.ehsannarmani.compose_charts.models.PopupProperties

@Composable
fun ChartSection(state: HomeUiState) {

    val values = state.campaigns.map { it.profit }

    if (values.isEmpty()) return

    val textColor = MaterialTheme.colorScheme.onSurface
    val primaryColor = MaterialTheme.colorScheme.primary

    val line = Line(
        label = "Profit",
        values = values,
        color = SolidColor(primaryColor),
        firstGradientFillColor = primaryColor.copy(alpha = 0.4f),
        secondGradientFillColor = Color.Transparent
    )

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Performance",
                color = textColor,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(12.dp))

            LineChart(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),

                data = listOf(line),

                labelHelperProperties = LabelHelperProperties(
                    textStyle = TextStyle(
                        color = textColor,
                        fontSize = 12.sp
                    )
                ),

                labelProperties = LabelProperties(
                    enabled = true,
                    textStyle = TextStyle(
                        color = textColor,
                        fontSize = 12.sp
                    )
                ),

                indicatorProperties = HorizontalIndicatorProperties(
                    textStyle = TextStyle(
                        color = textColor,
                        fontSize = 12.sp
                    )
                ),

                popupProperties = PopupProperties(
                    textStyle = TextStyle(
                        color = textColor
                    ),
                    containerColor = MaterialTheme.colorScheme.surface
                ),

                gridProperties = GridProperties(
                    enabled = true
                ),

                dividerProperties = DividerProperties(
                    enabled = true
                )
            )
        }
    }
}