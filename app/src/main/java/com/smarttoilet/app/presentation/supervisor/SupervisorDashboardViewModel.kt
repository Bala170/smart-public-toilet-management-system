package com.smarttoilet.app.presentation.supervisor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarttoilet.app.domain.model.Alert
import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase
import com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SupervisorDashboardUiState(
    val user: User? = null,
    val toilets: List<Toilet> = emptyList(),
    val activeAlerts: List<Alert> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val selectedTabIndex: Int = 0 // 0=Dashboard, 1=Analytics, 2=Alerts
)

@HiltViewModel
class SupervisorDashboardViewModel @Inject constructor(
    private val getAllToiletsUseCase: GetAllToiletsUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val alertRepository: AlertRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SupervisorDashboardUiState())
    val uiState: StateFlow<SupervisorDashboardUiState> = _uiState.asStateFlow()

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
                when (result) {
                    is Result.Success -> _uiState.update { it.copy(activeAlerts = result.data) }
                    is Result.Error -> {}
                    is Result.Loading -> {}
                }
            }
        }
    }

    fun selectTab(index: Int) {
        _uiState.update { it.copy(selectedTabIndex = index) }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    // Computed properties for dashboard summary
    val totalToilets: Int get() = _uiState.value.toilets.size
    val greenCount: Int get() = _uiState.value.toilets.count { it.status == com.smarttoilet.app.domain.model.ToiletStatus.GREEN }
    val yellowCount: Int get() = _uiState.value.toilets.count { it.status == com.smarttoilet.app.domain.model.ToiletStatus.YELLOW }
    val redCount: Int get() = _uiState.value.toilets.count { it.status == com.smarttoilet.app.domain.model.ToiletStatus.RED }
    val averageHygieneScore: Int get() {
        val toilets = _uiState.value.toilets
        return if (toilets.isEmpty()) 0 else toilets.map { it.currentHygieneScore }.average().toInt()
    }
}
