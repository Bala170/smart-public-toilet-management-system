package com.smarttoilet.app.presentation.supervisor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import com.smarttoilet.app.presentation.common.components.*
import com.smarttoilet.app.presentation.common.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupervisorDashboardScreen(
    onNavigateToToiletDetail: (String) -> Unit,
    onNavigateToAnalytics: () -> Unit,
    onNavigateToAlerts: () -> Unit,
    onLogout: () -> Unit,
    viewModel: SupervisorDashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    uiState.errorMessage?.let { error ->
        ErrorDialog(message = error, onDismiss = viewModel::clearError)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Supervisor Dashboard")
                        uiState.user?.let {
                            Text(
                                text = "Welcome, ${it.displayName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                },
                actions = {
                    // Alert badge
                    BadgedBox(
                        badge = {
                            if (uiState.activeAlerts.isNotEmpty()) {
                                Badge { Text("${uiState.activeAlerts.size}") }
                            }
                        }
                    ) {
                        IconButton(onClick = onNavigateToAlerts) {
                            Icon(Icons.Default.Notifications, contentDescription = "Alerts")
                        }
                    }
                    IconButton(onClick = onNavigateToAnalytics) {
                        Icon(Icons.Default.Analytics, contentDescription = "Analytics")
                    }
                    IconButton(onClick = {
                        viewModel.logout()
                        onLogout()
                    }) {
                        Icon(Icons.Default.Logout, contentDescription = "Logout")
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
                // Summary cards row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SummaryCard(
                            title = "Total",
                            value = "${uiState.toilets.size}",
                            icon = Icons.Default.Bathroom,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCard(
                            title = "Clean",
                            value = "${uiState.toilets.count { it.status == ToiletStatus.GREEN }}",
                            icon = Icons.Default.CheckCircle,
                            containerColor = StatusGreenLight,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCard(
                            title = "Warning",
                            value = "${uiState.toilets.count { it.status == ToiletStatus.YELLOW }}",
                            icon = Icons.Default.Warning,
                            containerColor = StatusYellowLight,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCard(
                            title = "Critical",
                            value = "${uiState.toilets.count { it.status == ToiletStatus.RED }}",
                            icon = Icons.Default.Error,
                            containerColor = StatusRedLight,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Average Hygiene Score
                item {
                    val avgScore = if (uiState.toilets.isEmpty()) 0
                    else uiState.toilets.map { it.currentHygieneScore }.average().toInt()
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Average Hygiene Score",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${uiState.activeAlerts.size} active alert(s)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (uiState.activeAlerts.isNotEmpty())
                                        MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            HygieneScoreIndicator(
                                score = avgScore,
                                size = 64.dp,
                                strokeWidth = 5.dp
                            )
                        }
                    }
                }

                // Section header
                item {
                    Text(
                        text = "All Toilets",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Toilets list — supervisor sees sensor data
                if (uiState.toilets.isEmpty()) {
                    item {
                        EmptyStateView(
                            icon = {
                                Icon(
                                    Icons.Default.Bathroom,
                                    contentDescription = null,
                                    modifier = Modifier.size(48.dp)
                                )
                            },
                            message = "No Toilets\nNo toilets found in the system."
                        )
                    }
                } else {
                    items(uiState.toilets, key = { it.toiletId }) { toilet ->
                        val alertCount = uiState.activeAlerts.count { it.toiletId == toilet.toiletId }
                        ToiletCard(
                            toilet = toilet,
                            showSensorData = true,
                            alertMessage = if (alertCount > 0) "$alertCount active alert(s)" else null,
                            onClick = { onNavigateToToiletDetail(toilet.toiletId) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    containerColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
