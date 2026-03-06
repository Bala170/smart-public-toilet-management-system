package com.smarttoilet.app.presentation.common.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Simple bar chart composable using Canvas.
 * Displays labeled bars with values - no external library needed.
 */
@Composable
fun SimpleBarChart(
    data: List<Pair<String, Float>>,
    modifier: Modifier = Modifier,
    barColor: Color = MaterialTheme.colorScheme.primary,
    maxValue: Float = data.maxOfOrNull { it.second } ?: 100f
) {
    if (data.isEmpty()) return

    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            val barCount = data.size
            val totalWidth = size.width
            val chartHeight = size.height - 20f
            val barWidth = (totalWidth / (barCount * 2 + 1)).coerceAtLeast(16f)
            val spacing = barWidth

            data.forEachIndexed { index, (_, value) ->
                val barHeight = if (maxValue > 0) (value / maxValue) * chartHeight else 0f
                val x = spacing + index * (barWidth + spacing)
                val y = chartHeight - barHeight

                // Bar
                drawRect(
                    color = barColor.copy(alpha = 0.8f),
                    topLeft = Offset(x, y),
                    size = Size(barWidth, barHeight)
                )

                // Value text on top
                // (Canvas text is complex, we use the labels row below instead)
            }

            // Baseline
            drawLine(
                color = Color.Gray.copy(alpha = 0.3f),
                start = Offset(0f, chartHeight),
                end = Offset(totalWidth, chartHeight),
                strokeWidth = 1f
            )
        }

        // Labels row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            data.forEach { (label, value) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "${value.toInt()}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = barColor,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

/**
 * Simple line chart composable using Canvas.
 * Plots data points connected by lines with filled area below.
 */
@Composable
fun SimpleLineChart(
    data: List<Pair<String, Float>>,
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary,
    maxValue: Float = (data.maxOfOrNull { it.second } ?: 100f) * 1.1f,
    minValue: Float = (data.minOfOrNull { it.second } ?: 0f) * 0.9f
) {
    if (data.size < 2) return

    val range = (maxValue - minValue).coerceAtLeast(1f)

    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            val totalWidth = size.width
            val chartHeight = size.height - 20f
            val pointSpacing = totalWidth / (data.size - 1).coerceAtLeast(1)

            val points = data.mapIndexed { index, (_, value) ->
                val x = index * pointSpacing
                val y = chartHeight - ((value - minValue) / range) * chartHeight
                Offset(x, y)
            }

            // Fill area under line
            val fillPath = Path().apply {
                moveTo(points.first().x, chartHeight)
                points.forEach { lineTo(it.x, it.y) }
                lineTo(points.last().x, chartHeight)
                close()
            }
            drawPath(
                path = fillPath,
                color = lineColor.copy(alpha = 0.1f)
            )

            // Draw line
            for (i in 0 until points.size - 1) {
                drawLine(
                    color = lineColor,
                    start = points[i],
                    end = points[i + 1],
                    strokeWidth = 3f,
                    cap = StrokeCap.Round
                )
            }

            // Draw dots
            points.forEach { point ->
                drawCircle(
                    color = lineColor,
                    radius = 5f,
                    center = point
                )
                drawCircle(
                    color = Color.White,
                    radius = 3f,
                    center = point
                )
            }

            // Baseline
            drawLine(
                color = Color.Gray.copy(alpha = 0.3f),
                start = Offset(0f, chartHeight),
                end = Offset(totalWidth, chartHeight),
                strokeWidth = 1f
            )
        }

        // Labels row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            data.forEach { (label, value) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "${value.toInt()}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = lineColor,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
