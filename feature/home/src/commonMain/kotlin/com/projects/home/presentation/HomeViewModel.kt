package com.projects.home.presentation

import androidx.lifecycle.ViewModel
import com.projects.network.service.SignInData

sealed interface HomeUiEvent {
    object ButtonClicked : HomeUiEvent
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val user: SignInData? = null,
    val successMessage: String? = null,
    val errorMessage: String? = null
)


class HomeViewModel(

) : ViewModel() {

}