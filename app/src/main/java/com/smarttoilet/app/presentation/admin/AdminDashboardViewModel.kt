package com.smarttoilet.app.presentation.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarttoilet.app.data.simulator.DatabaseSeeder
import com.smarttoilet.app.data.simulator.SensorSimulator
import com.smarttoilet.app.domain.model.*
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.AuthRepository
import com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase
import com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase
import com.smarttoilet.app.domain.usecase.report.GenerateReportUseCase
import com.smarttoilet.app.domain.usecase.report.ExportPdfUseCase
import com.smarttoilet.app.domain.usecase.report.ExportCsvUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AdminDashboardUiState(
    val user: User? = null,
    val toilets: List<Toilet> = emptyList(),
    val activeAlerts: List<Alert> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val report: Report? = null,
    val isGeneratingReport: Boolean = false,
    val exportSuccess: String? = null,
    val isSimulatorRunning: Boolean = false
)

@HiltViewModel
class AdminDashboardViewModel @Inject constructor(
    private val getAllToiletsUseCase: GetAllToiletsUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val generateReportUseCase: GenerateReportUseCase,
    private val exportPdfUseCase: ExportPdfUseCase,
    private val exportCsvUseCase: ExportCsvUseCase,
    private val alertRepository: AlertRepository,
    private val authRepository: AuthRepository,
    private val databaseSeeder: DatabaseSeeder,
    private val sensorSimulator: SensorSimulator
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdminDashboardUiState())
    val uiState: StateFlow<AdminDashboardUiState> = _uiState.asStateFlow()

    init {
        loadUser()
        observeToilets()
        observeAlerts()
    }

    private fun loadUser() {
        viewModelScope.launch {
            try {
                val user = getCurrentUserUseCase()
                _uiState.update { it.copy(user = user) }
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    private fun observeToilets() {
        viewModelScope.launch {
            getAllToiletsUseCase().collect { result ->
                when (result) {
                    is Result.Success -> _uiState.update {
                        it.copy(toilets = result.data, isLoading = false)
                    }
                    is Result.Error -> _uiState.update {
                        it.copy(errorMessage = result.message, isLoading = false)
                    }
                    is Result.Loading -> _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    private fun observeAlerts() {
        viewModelScope.launch {
            alertRepository.getActiveAlerts().collect { result ->
                if (result is Result.Success) {
                    _uiState.update { it.copy(activeAlerts = result.data) }
                }
            }
        }
    }

    fun generateReport(startDate: Long, endDate: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isGeneratingReport = true) }
            when (val result = generateReportUseCase(
                type = ReportType.CUSTOM,
                zone = null,
                periodStart = startDate,
                periodEnd = endDate,
                generatedBy = _uiState.value.user?.uid ?: "admin"
            )) {
                is Result.Success -> _uiState.update {
                    it.copy(report = result.data, isGeneratingReport = false)
                }
                is Result.Error -> _uiState.update {
                    it.copy(errorMessage = result.message, isGeneratingReport = false)
                }
                is Result.Loading -> {}
            }
        }
    }

    fun exportReportPdf() {
        val report = _uiState.value.report ?: return
        viewModelScope.launch {
            when (val result = exportPdfUseCase(report)) {
                is Result.Success -> _uiState.update {
                    it.copy(exportSuccess = "PDF exported: ${result.data}")
                }
                is Result.Error -> _uiState.update {
                    it.copy(errorMessage = result.message)
                }
                is Result.Loading -> {}
            }
        }
    }

    fun exportReportCsv() {
        val report = _uiState.value.report ?: return
        viewModelScope.launch {
            when (val result = exportCsvUseCase(report)) {
                is Result.Success -> _uiState.update {
                    it.copy(exportSuccess = "CSV exported: ${result.data}")
                }
                is Result.Error -> _uiState.update {
                    it.copy(errorMessage = result.message)
                }
                is Result.Loading -> {}
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }

    fun seedDemoData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                databaseSeeder.seedDemoData()
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = null)
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = "Seeding failed: ${e.message}")
                }
            }
        }
    }

    fun toggleSimulator(enable: Boolean) {
        if (enable) {
            sensorSimulator.start(30_000L)
        } else {
            sensorSimulator.stop()
        }
        _uiState.update { it.copy(isSimulatorRunning = sensorSimulator.isRunning) }
    }

    fun simulateOnce() {
        viewModelScope.launch {
            try {
                sensorSimulator.simulateOnce()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Simulation failed: ${e.message}") }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun clearExportSuccess() {
        _uiState.update { it.copy(exportSuccess = null) }
    }
}
