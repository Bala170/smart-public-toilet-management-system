package com.smarttoilet.app.presentation

import androidx.lifecycle.ViewModel
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        // Check local session synchronously — no network call needed
        val sessionUser = null // Always start fresh; user must log in every app launch
        _uiState.update {
            it.copy(
                isLoading = false,
                isLoggedIn = false,
                user = sessionUser
            )
        }
    }
}

data class MainUiState(
    val isLoading: Boolean = false,   // No async check needed — starts false
    val isLoggedIn: Boolean = false,
    val user: User? = null
)
