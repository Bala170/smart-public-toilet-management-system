package com.smarttoilet.app.presentation.staff

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarttoilet.app.domain.model.*
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.AuthRepository
import com.smarttoilet.app.domain.repository.CleaningLogRepository
import com.smarttoilet.app.domain.repository.ToiletRepository
import com.smarttoilet.app.domain.usecase.cleaning.MarkAsCleanedUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StaffToiletDetailUiState(
    val toilet: Toilet? = null,
    val alerts: List<Alert> = emptyList(),
    val cleaningLogs: List<CleaningLog> = emptyList(),
    val isLoading: Boolean = true,
    val isCleaning: Boolean = false,
    val showConfirmDialog: Boolean = false,
    val cleaningSuccess: Boolean = false,
    val errorMessage: String? = null
)

/**
 * ViewModel for Staff Toilet Detail screen.
 * Provides toilet info, active alerts, cleaning logs,
 * and the "Mark as Cleaned" action.
 */
@HiltViewModel
class StaffToiletDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val toiletRepository: ToiletRepository,
    private val alertRepository: AlertRepository,
    private val cleaningLogRepository: CleaningLogRepository,
    private val authRepository: AuthRepository,
    private val markAsCleanedUseCase: MarkAsCleanedUseCase
) : ViewModel() {

    private val toiletId: String = savedStateHandle["toiletId"] ?: ""

    private val _uiState = MutableStateFlow(StaffToiletDetailUiState())
    val uiState: StateFlow<StaffToiletDetailUiState> = _uiState.asStateFlow()

    init {
        loadToiletData()
        loadAlerts()
        loadCleaningLogs()
    }

    private fun loadToiletData() {
        viewModelScope.launch {
            toiletRepository.observeToilet(toiletId).collect { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.update { it.copy(toilet = result.data, isLoading = false) }
                    }
                    is Result.Error -> {
                        _uiState.update { it.copy(errorMessage = result.message, isLoading = false) }
                    }
                    is Result.Loading -> {}
                }
            }
        }
    }

    private fun loadAlerts() {
        viewModelScope.launch {
            alertRepository.getAlertsByToilet(toiletId).collect { result ->
                if (result is Result.Success) {
                    _uiState.update { it.copy(alerts = result.data) }
                }
            }
        }
    }

    private fun loadCleaningLogs() {
        viewModelScope.launch {
            cleaningLogRepository.getCleaningLogsForToilet(toiletId, 5).collect { result ->
                if (result is Result.Success) {
                    _uiState.update { it.copy(cleaningLogs = result.data) }
                }
            }
        }
    }

    fun showConfirmDialog() {
        _uiState.update { it.copy(showConfirmDialog = true) }
    }

    fun dismissConfirmDialog() {
        _uiState.update { it.copy(showConfirmDialog = false) }
    }

    /**
     * Mark the toilet as cleaned.
     * Resets hygiene score, resolves alerts, creates cleaning log.
     */
    fun markAsCleaned() {
        val toilet = _uiState.value.toilet ?: return

        viewModelScope.launch {
            _uiState.update { it.copy(isCleaning = true, showConfirmDialog = false) }

            val user = authRepository.getCurrentUser()
            if (user == null) {
                _uiState.update { it.copy(isCleaning = false, errorMessage = "Not authenticated") }
                return@launch
            }

            val result = markAsCleanedUseCase(
                toilet = toilet,
                staffId = user.uid,
                staffName = user.displayName
            )

            when (result) {
                is Result.Success -> {
                    _uiState.update {
                        it.copy(isCleaning = false, cleaningSuccess = true)
                    }
                }
                is Result.Error -> {
                    _uiState.update {
                        it.copy(isCleaning = false, errorMessage = result.message)
                    }
                }
                is Result.Loading -> {}
            }
        }
    }

    fun clearMessages() {
        _uiState.update { it.copy(errorMessage = null, cleaningSuccess = false) }
    }
}
