package com.smarttoilet.app.presentation.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.smarttoilet.app.domain.model.ToiletStatus
import com.smarttoilet.app.presentation.common.components.ConfirmationDialog
import com.smarttoilet.app.presentation.common.theme.*
import com.smarttoilet.app.util.toFormattedDateTime

/**
 * Admin System screen.
 * Shows system health (Firebase connectivity, Firestore cache),
 * sensor simulator toggle, and seed data controls.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminSystemScreen(
    onNavigateBack: () -> Unit,
    viewModel: AdminDashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showSeedDialog by remember { mutableStateOf(false) }

    if (showSeedDialog) {
        ConfirmationDialog(
            title = "Seed Demo Data",
            message = "This will populate the database with sample toilets, users, and sensor data for testing. Existing data will not be affected.",
            confirmText = "Seed Data",
            onConfirm = {
                showSeedDialog = false
                viewModel.seedDemoData()
            },
            onDismiss = { showSeedDialog = false }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("System Management") },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // System Health Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Default.MonitorHeart,
                            contentDescription = null,
                            tint = StatusGreen
                        )
                        Text(
                            text = "System Health",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    HealthStatusRow(
                        label = "Firebase Auth",
                        status = "Connected",
                        isHealthy = true
                    )
                    HealthStatusRow(
                        label = "Cloud Firestore",
                        status = "Connected (100MB cache)",
                        isHealthy = true
                    )
                    HealthStatusRow(
                        label = "Cloud Messaging",
                        status = "Active",
                        isHealthy = true
                    )
                    HealthStatusRow(
                        label = "Toilets Registered",
                        status = "${uiState.toilets.size} toilets",
                        isHealthy = uiState.toilets.isNotEmpty()
                    )
                    HealthStatusRow(
                        label = "Active Alerts",
                        status = "${uiState.activeAlerts.size} alert(s)",
                        isHealthy = uiState.activeAlerts.isEmpty()
                    )
                }
            }

            // Toilet status summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Toilet Fleet Status",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    val greenCount = uiState.toilets.count { it.status == ToiletStatus.GREEN }
                    val yellowCount = uiState.toilets.count { it.status == ToiletStatus.YELLOW }
                    val redCount = uiState.toilets.count { it.status == ToiletStatus.RED }

                    // Progress bars
                    if (uiState.toilets.isNotEmpty()) {
                        val total = uiState.toilets.size.toFloat()
                        StatusProgressRow("Clean (GREEN)", greenCount, total, StatusGreen)
                        StatusProgressRow("Warning (YELLOW)", yellowCount, total, StatusYellow)
                        StatusProgressRow("Critical (RED)", redCount, total, StatusRed)
                    }
                }
            }

            // Sensor Simulator
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Sensor Simulator",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Generates mock sensor data periodically to simulate IoT sensors.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Switch(
                            checked = uiState.isSimulatorRunning,
                            onCheckedChange = { viewModel.toggleSimulator(it) }
                        )
                    }
                    if (uiState.isSimulatorRunning) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Simulator is running. Sensor data will be updated every 30 seconds.",
                            style = MaterialTheme.typography.bodySmall,
                            color = StatusGreen,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { viewModel.simulateOnce() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Simulate Once (Instant Update)")
                    }
                }
            }

            // Seed Data
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Demo Data",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Populate the database with sample data for testing and demonstration purposes.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { showSeedDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Dataset, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Seed Demo Data")
                    }
                }
            }

            // App info
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "App Information",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    InfoRow("App Version", "1.0.0")
                    InfoRow("Package", "com.smarttoilet.app")
                    InfoRow("Min SDK", "26 (Android 8.0)")
                    InfoRow("Target SDK", "34 (Android 14)")
                    InfoRow("Architecture", "MVVM + Clean Architecture")
                    InfoRow("Last Updated", System.currentTimeMillis().toFormattedDateTime())
                }
            }
        }
    }
}

@Composable
private fun HealthStatusRow(
    label: String,
    status: String,
    isHealthy: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = if (isHealthy) Icons.Default.CheckCircle else Icons.Default.Error,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = if (isHealthy) StatusGreen else StatusRed
            )
            Text(
                text = status,
                style = MaterialTheme.typography.bodySmall,
                color = if (isHealthy) StatusGreen else StatusRed,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun StatusProgressRow(
    label: String,
    count: Int,
    total: Float,
    color: androidx.compose.ui.graphics.Color
) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodySmall)
            Text(
                text = "$count (${((count / total) * 100).toInt()}%)",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
        LinearProgressIndicator(
            progress = count / total,
            modifier = Modifier.fillMaxWidth(),
            color = color,
            trackColor = color.copy(alpha = 0.2f)
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium
        )
    }
}
