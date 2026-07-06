package com.projects.auth.presentation.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.common.network.Response
import com.projects.common.util.JwtParser
import com.projects.domain.usecase.SignInUseCase
import com.projects.session.SessionManager
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface SignInUiEvent {
    data class EmailChanged(val email: String) : SignInUiEvent
    data class PasswordChanged(val password: String) : SignInUiEvent
    object SignInClicked : SignInUiEvent
}

sealed interface SignInEvent {
    data class Success(val token: String) : SignInEvent
    data class Error(val message: String) : SignInEvent
}

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null
)

class SignInViewModel(
    private val signInUseCase: SignInUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState = _uiState.asStateFlow()

    private val _eventFlow = MutableSharedFlow<SignInEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    fun onEvent(event: SignInUiEvent) {
        when (event) {
            is SignInUiEvent.EmailChanged -> {
                _uiState.update {
                    it.copy(
                        email = event.email,
                        errorMessage = null,
                        successMessage = null
                    )
                }
            }

            is SignInUiEvent.PasswordChanged -> {
                _uiState.update {
                    it.copy(
                        password = event.password,
                        errorMessage = null,
                        successMessage = null
                    )
                }
            }

            SignInUiEvent.SignInClicked -> {
                signIn()
            }
        }
    }

    private fun signIn() {
        val email = _uiState.value.email
        val password = _uiState.value.password

        if (email.isBlank() || password.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Fields cannot be empty") }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                    successMessage = null
                )
            }

            when (val response = signInUseCase(email, password)) {
                is Response.Success -> {
                    val token = response.data?.accessToken ?: "No token found"
                    val payload = JwtParser.parse(token)
                    sessionManager.saveSession(
                        token = token,
                        userId = payload?.id,
                        email = payload?.email,
                        role = payload?.role
                    )
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Signed in successfully!"
                        )
                    }
                    _eventFlow.emit(SignInEvent.Success(token))
                }

                is Response.Error -> {
                    val message = response.message ?: "Authentication failed"
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = message
                        )
                    }
                    _eventFlow.emit(SignInEvent.Error(message))
                }

                is Response.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }
}
