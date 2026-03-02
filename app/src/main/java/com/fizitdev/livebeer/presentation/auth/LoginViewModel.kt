package com.fizitdev.livebeer.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.usecase.LoginUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class LoginError {
    EMPTY_PHONE,
    NOT_FOUND
}

data class LoginUiState(
    val phone: String = "",
    val isSubmitting: Boolean = false,
    val error: LoginError? = null,
    val success: Boolean = false
)

class LoginViewModel @Inject constructor(
    private val loginUserUseCase: LoginUserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onPhoneChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            phone = value.filterIndexed { index, c ->
                c.isDigit() || (index == 0 && c == '+')
            },
            error = null
        )
    }

    fun onSubmit() {
        val state = _uiState.value
        if (state.phone.isBlank()) {
            _uiState.value = state.copy(error = LoginError.EMPTY_PHONE)
            return
        }

        viewModelScope.launch {
            _uiState.value = state.copy(isSubmitting = true, error = null)
            val ok = loginUserUseCase(state.phone)
            if (ok) {
                _uiState.value = _uiState.value.copy(isSubmitting = false, success = true)
            } else {
                _uiState.value = _uiState.value.copy(
                    isSubmitting = false,
                    error = LoginError.NOT_FOUND
                )
            }
        }
    }

    fun onSuccessHandled() {
        _uiState.value = _uiState.value.copy(success = false)
    }
}
