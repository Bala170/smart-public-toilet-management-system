package com.smarttoilet.app.presentation.staff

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
import com.smarttoilet.app.presentation.common.components.*
import com.smarttoilet.app.presentation.common.theme.StatusGreen
import com.smarttoilet.app.util.toFormattedDateTime
import com.smarttoilet.app.util.toRelativeTimeString

/**
 * Staff Toilet Detail screen.
 * Shows full toilet info (no raw sensor data), active alerts,
 * cleaning log history, and the "Mark as Cleaned" button.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffToiletDetailScreen(
    toiletId: String,
    onNavigateBack: () -> Unit,
    viewModel: StaffToiletDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Snackbar for success message
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(uiState.cleaningSuccess) {
        if (uiState.cleaningSuccess) {
            snackbarHostState.showSnackbar("Toilet marked as cleaned successfully!")
            viewModel.clearMessages()
        }
    }

    // Confirmation dialog
    if (uiState.showConfirmDialog) {
        ConfirmationDialog(
            title = "Mark as Cleaned",
            message = "Are you sure you want to mark this toilet as cleaned? This will reset the hygiene score and resolve all active alerts.",
            confirmText = "Mark as Cleaned",
            onConfirm = viewModel::markAsCleaned,
            onDismiss = viewModel::dismissConfirmDialog
        )
    }

    // Error dialog
    uiState.errorMessage?.let { error ->
        ErrorDialog(
            message = error,
            onDismiss = viewModel::clearMessages
        )
    }

    LoadingOverlay(isLoading = uiState.isCleaning, message = "Marking as cleaned...")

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
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            // Prominent "Mark as Cleaned" button
            Surface(
                shadowElevation = 8.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Button(
                    onClick = viewModel::showConfirmDialog,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = StatusGreen
                    ),
                    enabled = !uiState.isCleaning
                ) {
                    Icon(Icons.Default.CleaningServices, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Mark as Cleaned",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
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
                // Toilet info card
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
                                Spacer(modifier = Modifier.height(12.dp))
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
                            }
                        }
                    }
                }

                // Active Alerts section
                if (uiState.alerts.isNotEmpty()) {
                    item {
                        Text(
                            text = "Active Alerts",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    items(uiState.alerts) { alert ->
                        AlertBanner(
                            message = alert.description,
                            visible = true
                        )
                    }
                }

                // Cleaning History section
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

                // Bottom spacing for the fixed button
                item {
                    Spacer(modifier = Modifier.height(72.dp))
                }
            }
        }
    }
}
