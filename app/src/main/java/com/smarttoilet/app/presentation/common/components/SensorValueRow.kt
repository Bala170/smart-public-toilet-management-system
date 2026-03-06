package com.smarttoilet.app.presentation.common.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.smarttoilet.app.presentation.common.theme.SensorBlue
import com.smarttoilet.app.presentation.common.theme.SensorOrange
import com.smarttoilet.app.presentation.common.theme.SensorPurple

/**
 * Row displaying a single sensor value with icon, label, value, and unit.
 * Used in Supervisor/Admin toilet detail screens.
 */
@Composable
fun SensorValueRow(
    icon: ImageVector,
    label: String,
    value: String,
    unit: String,
    modifier: Modifier = Modifier,
    iconTint: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = iconTint,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "$value $unit",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

/**
 * Convenience composable for displaying all sensor values of a toilet.
 */
@Composable
fun SensorDataSection(
    usageCount: Int,
    odorPpm: Double,
    humidity: Double,
    temperature: Double,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        SensorValueRow(
            icon = Icons.Default.People,
            label = "Usage Today",
            value = usageCount.toString(),
            unit = "uses",
            iconTint = SensorBlue
        )
        SensorValueRow(
            icon = Icons.Default.Air,
            label = "Odor Level",
            value = "%.1f".format(odorPpm),
            unit = "PPM",
            iconTint = SensorOrange
        )
        SensorValueRow(
            icon = Icons.Default.WaterDrop,
            label = "Humidity",
            value = "%.1f".format(humidity),
            unit = "%",
            iconTint = SensorBlue
        )
        SensorValueRow(
            icon = Icons.Default.Thermostat,
            label = "Temperature",
            value = "%.1f".format(temperature),
            unit = "°C",
            iconTint = SensorPurple
        )
    }
}
