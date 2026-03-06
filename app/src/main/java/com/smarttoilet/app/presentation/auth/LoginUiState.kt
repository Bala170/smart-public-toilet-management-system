package com.smarttoilet.app.presentation.auth

import com.smarttoilet.app.domain.model.User

/**
 * UI state for the Login screen.
 */
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val loginSuccess: User? = null
)
