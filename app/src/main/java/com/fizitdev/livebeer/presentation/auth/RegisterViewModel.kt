package com.fizitdev.livebeer.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.usecase.RegisterUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RegisterUiState(
    val phone: String = "",
    val name: String = "",
    val birthEpochDay: Long? = null,
    val isAgreementChecked: Boolean = false,
    val isSubmitting: Boolean = false,
    val hasValidationError: Boolean = false,
    val success: Boolean = false
)

class RegisterViewModel @Inject constructor(
    private val registerUserUseCase: RegisterUserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onPhoneChanged(value: String) {
        _uiState.value = _uiState.value.copy(
            phone = value.filterIndexed { index, c ->
                c.isDigit() || (index == 0 && c == '+')
            },
            hasValidationError = false
        )
    }

    fun onNameChanged(value: String) {
        _uiState.value = _uiState.value.copy(name = value, hasValidationError = false)
    }

    fun onBirthDateSelected(epochDay: Long) {
        _uiState.value = _uiState.value.copy(birthEpochDay = epochDay, hasValidationError = false)
    }

    fun onAgreementChanged(checked: Boolean) {
        _uiState.value = _uiState.value.copy(isAgreementChecked = checked, hasValidationError = false)
    }

    fun onSubmit() {
        val state = _uiState.value
        if (state.phone.isBlank() || state.name.isBlank() || state.birthEpochDay == null || !state.isAgreementChecked) {
            _uiState.value = state.copy(hasValidationError = true)
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSubmitting = true, hasValidationError = false)
            registerUserUseCase(
                phone = state.phone,
                name = state.name,
                birthEpochDay = state.birthEpochDay
            )
            _uiState.value = _uiState.value.copy(isSubmitting = false, success = true)
        }
    }

    fun onSuccessHandled() {
        _uiState.value = _uiState.value.copy(success = false)
    }
}
