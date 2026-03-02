package com.fizitdev.livebeer.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.usecase.SetGuestLoginUseCase
import com.fizitdev.livebeer.domain.usecase.ShouldSkipAuthUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthChoiceUiState(
    val isChecking: Boolean = true,
    val shouldNavigateToApp: Boolean = false
)

class AuthChoiceViewModel @Inject constructor(
    private val shouldSkipAuthUseCase: ShouldSkipAuthUseCase,
    private val setGuestLoginUseCase: SetGuestLoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthChoiceUiState())
    val uiState: StateFlow<AuthChoiceUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val skip = shouldSkipAuthUseCase()
            _uiState.value = _uiState.value.copy(
                isChecking = false,
                shouldNavigateToApp = skip
            )
        }
    }

    fun onContinueAsGuestClicked() {
        viewModelScope.launch {
            setGuestLoginUseCase()
            _uiState.value = _uiState.value.copy(shouldNavigateToApp = true)
        }
    }

    fun onNavigationHandled() {
        _uiState.value = _uiState.value.copy(shouldNavigateToApp = false)
    }
}
