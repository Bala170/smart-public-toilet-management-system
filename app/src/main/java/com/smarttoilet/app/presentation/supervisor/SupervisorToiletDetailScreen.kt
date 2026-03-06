package com.smarttoilet.app.presentation.supervisor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smarttoilet.app.domain.model.AlertStatus
import com.smarttoilet.app.presentation.common.components.*
import com.smarttoilet.app.presentation.common.theme.*
import com.smarttoilet.app.util.toFormattedDateTime
import com.smarttoilet.app.util.toRelativeTimeString

/**
 * Supervisor Toilet Detail screen.
 * Shows full sensor data, cleaning log table, alert history,
 * and the ability to acknowledge alerts.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupervisorToiletDetailScreen(
    toiletId: String,
    onNavigateBack: () -> Unit,
    viewModel: SupervisorToiletDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    uiState.errorMessage?.let { error ->
        ErrorDialog(message = error, onDismiss = viewModel::clearError)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(uiState.toilet?.name ?: "Toilet Detail") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Toilet overview card
                item {
                    uiState.toilet?.let { toilet ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = toilet.name,
                                            style = MaterialTheme.typography.headlineSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Zone: ${toilet.zone} • ID: ${toilet.toiletId}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    HygieneScoreIndicator(
                                        score = toilet.currentHygieneScore,
                                        size = 72.dp,
                                        strokeWidth = 6.dp
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    StatusChip(status = toilet.status)
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = "Last Cleaned",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Text(
                                            text = toilet.lastCleanedAt.toRelativeTimeString(),
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                                if (toilet.lastCleanedBy.isNotEmpty()) {
                                    Text(
                                        text = "Cleaned by: ${toilet.lastCleanedBy}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                // Sensor data section — visible to supervisor
                item {
                    uiState.toilet?.let { toilet ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Sensor Readings",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                SensorDataSection(
                                    usageCount = toilet.usageCountToday,
                                    odorPpm = toilet.odorPpm,
                                    humidity = toilet.humidity,
                                    temperature = toilet.temperature
                                )
                            }
                        }
                    }
                }

                // Active Alerts section
                item {
                    Text(
                        text = "Alerts (${uiState.alerts.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (uiState.alerts.isEmpty()) {
                    item {
                        Text(
                            text = "No active alerts for this toilet.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    items(uiState.alerts) { alert ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = when (alert.status) {
                                    AlertStatus.OPEN -> StatusRedLight
                                    AlertStatus.ACKNOWLEDGED -> StatusYellowLight
                                    AlertStatus.ESCALATED -> StatusRedLight
                                    AlertStatus.RESOLVED -> StatusGreenLight
                                }
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = alert.type.name.replace("_", " "),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = alert.description,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    Text(
                                        text = "Status: ${alert.status.name} • ${alert.createdAt.toRelativeTimeString()}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (alert.status == AlertStatus.OPEN) {
                                    FilledTonalButton(
                                        onClick = { viewModel.acknowledgeAlert(alert.alertId) }
                                    ) {
                                        Text("Acknowledge")
                                    }
                                }
                            }
                        }
                    }
                }

                // Cleaning log history
                item {
                    Text(
                        text = "Cleaning History",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (uiState.cleaningLogs.isEmpty()) {
                    item {
                        Text(
                            text = "No cleaning records yet.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    items(uiState.cleaningLogs) { log ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = log.staffName,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = log.cleanedAt.toFormattedDateTime(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = "Score: ${log.hygieneScoreAfter}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = StatusGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
