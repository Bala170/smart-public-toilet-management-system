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

/**
 * Cleaning Staff Dashboard screen.
 * Shows assigned toilet blocks with hygiene scores, status indicators,
 * and active alert messages. Pull-to-refresh supported.
 * No raw sensor data is displayed (hidden from staff).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StaffDashboardScreen(
    onToiletClick: (String) -> Unit,
    onLogout: () -> Unit,
    viewModel: StaffDashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "My Toilets",
                            style = MaterialTheme.typography.titleLarge
                        )
                        uiState.user?.let {
                            Text(
                                text = "Welcome, ${it.displayName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.logout()
                        onLogout()
                    }) {
                        Icon(Icons.Default.Logout, contentDescription = "Logout")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.errorMessage != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyStateView(
                        icon = {
                            Icon(
                                Icons.Default.Error,
                                contentDescription = "Error",
                                modifier = Modifier.size(48.dp),
                                tint = MaterialTheme.colorScheme.error
                            )
                        },
                        message = uiState.errorMessage ?: "An error occurred"
                    )
                }
            }

            uiState.toilets.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyStateView(
                        icon = {
                            Icon(
                                Icons.Default.CleaningServices,
                                contentDescription = "No toilets",
                                modifier = Modifier.size(48.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        message = "No toilet blocks assigned to you yet.\nContact your supervisor."
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Summary card
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val cleanCount = uiState.toilets.count {
                                it.currentHygieneScore >= 80
                            }
                            val needsCleaning = uiState.toilets.count {
                                it.currentHygieneScore < 60
                            }

                            SummaryCard(
                                title = "Total",
                                value = "${uiState.toilets.size}",
                                modifier = Modifier.weight(1f)
                            )
                            SummaryCard(
                                title = "Clean",
                                value = "$cleanCount",
                                modifier = Modifier.weight(1f),
                                valueColor = com.smarttoilet.app.presentation.common.theme.StatusGreen
                            )
                            SummaryCard(
                                title = "Needs Cleaning",
                                value = "$needsCleaning",
                                modifier = Modifier.weight(1f),
                                valueColor = com.smarttoilet.app.presentation.common.theme.StatusRed
                            )
                        }
                    }

                    // Toilet list
                    items(uiState.toilets, key = { it.toiletId }) { toilet ->
                        val alert = uiState.alerts[toilet.toiletId]
                        ToiletCard(
                            toilet = toilet,
                            onClick = { onToiletClick(toilet.toiletId) },
                            showSensorData = false, // Staff cannot see raw sensor data
                            alertMessage = alert?.description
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
    modifier: Modifier = Modifier,
    valueColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = valueColor
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
