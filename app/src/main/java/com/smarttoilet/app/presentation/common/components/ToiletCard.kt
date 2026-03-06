package com.smarttoilet.app.presentation.common.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.model.ToiletStatus
import com.smarttoilet.app.presentation.common.theme.*
import com.smarttoilet.app.util.toRelativeTimeString

/**
 * Reusable card composable displaying toilet information.
 * Shows different levels of detail based on the showSensorData flag.
 * Staff view: hides raw sensor data. Supervisor/Admin view: shows all data.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToiletCard(
    toilet: Toilet,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showSensorData: Boolean = false,
    alertMessage: String? = null
) {
    val cardColors = when (toilet.status) {
        ToiletStatus.GREEN -> CardDefaults.cardColors(containerColor = StatusGreenLight)
        ToiletStatus.YELLOW -> CardDefaults.cardColors(containerColor = StatusYellowLight)
        ToiletStatus.RED -> CardDefaults.cardColors(containerColor = StatusRedLight)
    }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Top row: Toilet name + Status chip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = toilet.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "ID: ${toilet.toiletId} • Zone: ${toilet.zone}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                HygieneScoreIndicator(
                    score = toilet.currentHygieneScore,
                    size = 56.dp,
                    strokeWidth = 5.dp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Status and last cleaned info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusChip(status = toilet.status)
                Text(
                    text = "Cleaned: ${toilet.lastCleanedAt.toRelativeTimeString()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Sensor data section (only for Supervisor/Admin)
            if (showSensorData) {
                Spacer(modifier = Modifier.height(8.dp))
                Divider()
                Spacer(modifier = Modifier.height(8.dp))
                SensorDataSection(
                    usageCount = toilet.usageCountToday,
                    odorPpm = toilet.odorPpm,
                    humidity = toilet.humidity,
                    temperature = toilet.temperature
                )
            }

            // Alert message banner
            if (!alertMessage.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                AlertBanner(
                    message = alertMessage,
                    visible = true
                )
            }
        }
    }
}
