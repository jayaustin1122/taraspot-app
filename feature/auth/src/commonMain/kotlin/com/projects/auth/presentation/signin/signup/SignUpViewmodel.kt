package com.projects.auth.presentation.signin.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.common.network.Response
import com.projects.common.util.JwtParser
import com.projects.domain.usecase.SignUpUseCase
import com.projects.session.SessionManager
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface SignUpUiEvent {
    data class EmailChanged(val email: String) : SignUpUiEvent
    data class PasswordChanged(val password: String) : SignUpUiEvent
    data class UserNameChanged(val name: String) : SignUpUiEvent
    data class ConfirmPasswordChanged(val confirmPassword: String) : SignUpUiEvent
    object SignUpClicked : SignUpUiEvent
}

sealed interface SignUpEvent {
    data class Success(val token: String) : SignUpEvent
    data class Error(val message: String) : SignUpEvent
}

data class SignUpUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    val successMessage: String? = null,
    val errorMessage: String? = null
)

class SignUpViewmodel(
    private val signUpUseCase: SignUpUseCase,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState = _uiState.asStateFlow()

    private val _eventFlow = MutableSharedFlow<SignUpEvent>()
    val eventFlow = _eventFlow.asSharedFlow()


    fun onEvent(event: SignUpUiEvent) {
        when (event) {
            is SignUpUiEvent.EmailChanged -> {
                _uiState.update {
                    it.copy(
                        email = event.email,
                        errorMessage = null,
                        successMessage = null
                    )
                }
            }

            is SignUpUiEvent.PasswordChanged -> {
                _uiState.update {
                    it.copy(
                        password = event.password,
                        errorMessage = null,
                        successMessage = null
                    )
                }
            }

            is SignUpUiEvent.ConfirmPasswordChanged -> {
                _uiState.update {
                    it.copy(
                        confirmPassword = event.confirmPassword,
                        errorMessage = null,
                        successMessage = null
                    )
                }
            }

            is SignUpUiEvent.UserNameChanged -> {
                _uiState.update {
                    it.copy(
                        name = event.name,
                        errorMessage = null,
                        successMessage = null
                    )
                }
            }

            SignUpUiEvent.SignUpClicked -> {
                signUp()
            }
        }
    }

    private fun signUp() {
        val name = _uiState.value.name
        val email = _uiState.value.email
        val password = _uiState.value.password
        val confirmPassword = _uiState.value.confirmPassword

        if (name.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Fields cannot be empty") }
            return
        }

        if (password != confirmPassword) {
            _uiState.update { it.copy(errorMessage = "Passwords do not match") }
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

            when (val response = signUpUseCase(name, email, password)) {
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
                            successMessage = "Signed up successfully!"
                        )
                    }
                    _eventFlow.emit(SignUpEvent.Success(token))
                }

                is Response.Error -> {
                    val message = response.message ?: "Authentication failed"
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = message
                        )
                    }
                    _eventFlow.emit(SignUpEvent.Error(message))
                }

                is Response.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }
}