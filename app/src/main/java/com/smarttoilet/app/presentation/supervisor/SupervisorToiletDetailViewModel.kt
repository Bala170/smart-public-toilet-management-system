package com.smarttoilet.app.presentation.supervisor

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarttoilet.app.domain.model.*
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.CleaningLogRepository
import com.smarttoilet.app.domain.repository.ToiletRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SupervisorToiletDetailUiState(
    val toilet: Toilet? = null,
    val alerts: List<Alert> = emptyList(),
    val cleaningLogs: List<CleaningLog> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

@HiltViewModel
class SupervisorToiletDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val toiletRepository: ToiletRepository,
    private val alertRepository: AlertRepository,
    private val cleaningLogRepository: CleaningLogRepository
) : ViewModel() {

    private val toiletId: String = savedStateHandle.get<String>("toiletId") ?: ""

    private val _uiState = MutableStateFlow(SupervisorToiletDetailUiState())
    val uiState: StateFlow<SupervisorToiletDetailUiState> = _uiState.asStateFlow()

    init {
        observeToilet()
        observeAlerts()
        observeCleaningLogs()
    }

    private fun observeToilet() {
        viewModelScope.launch {
            toiletRepository.observeToilet(toiletId).collect { result ->
                when (result) {
                    is Result.Success -> _uiState.update {
                        it.copy(toilet = result.data, isLoading = false)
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
            alertRepository.getAlertsByToilet(toiletId).collect { result ->
                if (result is Result.Success) {
                    _uiState.update { it.copy(alerts = result.data) }
                }
            }
        }
    }

    private fun observeCleaningLogs() {
        viewModelScope.launch {
            cleaningLogRepository.getCleaningLogsForToilet(toiletId).collect { result ->
                if (result is Result.Success) {
                    _uiState.update { it.copy(cleaningLogs = result.data.take(10)) }
                }
            }
        }
    }

    fun acknowledgeAlert(alertId: String) {
        viewModelScope.launch {
            alertRepository.updateAlertStatus(alertId, AlertStatus.ACKNOWLEDGED)
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
