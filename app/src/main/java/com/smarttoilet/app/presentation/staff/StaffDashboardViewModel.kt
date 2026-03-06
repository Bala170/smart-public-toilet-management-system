package com.smarttoilet.app.presentation.staff

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarttoilet.app.domain.model.Alert
import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.AuthRepository
import com.smarttoilet.app.domain.usecase.toilet.GetAssignedToiletsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * UI state for Staff Dashboard.
 */
data class StaffDashboardUiState(
    val user: User? = null,
    val toilets: List<Toilet> = emptyList(),
    val alerts: Map<String, Alert?> = emptyMap(), // toiletId -> latest alert
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

/**
 * ViewModel for the Cleaning Staff Dashboard.
 * Loads assigned toilets and their active alerts in real-time.
 * Staff can only see their assigned toilet blocks.
 */
@HiltViewModel
class StaffDashboardViewModel @Inject constructor(
    private val getAssignedToiletsUseCase: GetAssignedToiletsUseCase,
    private val authRepository: AuthRepository,
    private val alertRepository: AlertRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StaffDashboardUiState())
    val uiState: StateFlow<StaffDashboardUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            val user = authRepository.getCurrentUser()
            _uiState.update { it.copy(user = user) }

            if (user == null) {
                _uiState.update { it.copy(isLoading = false, errorMessage = "Not authenticated") }
                return@launch
            }

            // Observe assigned toilets in real-time
            getAssignedToiletsUseCase(user.uid).collect { result ->
                when (result) {
                    is Result.Success -> {
                        _uiState.update {
                            it.copy(toilets = result.data, isLoading = false, errorMessage = null)
                        }
                    }
                    is Result.Error -> {
                        _uiState.update {
                            it.copy(isLoading = false, errorMessage = result.message)
                        }
                    }
                    is Result.Loading -> {
                        _uiState.update { it.copy(isLoading = true) }
                    }
                }
            }
        }

        // Observe active alerts to map to toilets
        viewModelScope.launch {
            alertRepository.getActiveAlerts().collect { result ->
                if (result is Result.Success) {
                    val alertMap = result.data
                        .groupBy { it.toiletId }
                        .mapValues { (_, alerts) -> alerts.maxByOrNull { it.createdAt } }
                    _uiState.update { it.copy(alerts = alertMap) }
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }
}
