package com.fizitdev.livebeer.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.usecase.DeleteAccountUseCase
import com.fizitdev.livebeer.domain.usecase.GetLastLoginIsGuestUseCase
import com.fizitdev.livebeer.domain.usecase.GetProfileUseCase
import com.fizitdev.livebeer.domain.usecase.LogoutUseCase
import com.fizitdev.livebeer.domain.usecase.UpdateProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val phone: String = "",
    val name: String = "",
    val birthEpochDay: Long? = null,
    val smsNotificationsEnabled: Boolean = false,
    val loyaltyCode: String? = null
)

class ProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val updateProfileUseCase: UpdateProfileUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val deleteAccountUseCase: DeleteAccountUseCase,
    private val getLastLoginIsGuestUseCase: GetLastLoginIsGuestUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private val _loggedOut = MutableStateFlow(false)
    val loggedOut: StateFlow<Boolean> = _loggedOut.asStateFlow()

    private val _isGuest = MutableStateFlow(false)
    val isGuest: StateFlow<Boolean> = _isGuest.asStateFlow()

    init {
        viewModelScope.launch {
            _isGuest.value = getLastLoginIsGuestUseCase()
        }
        viewModelScope.launch {
            val profile = getProfileUseCase()
            if (profile != null) {
                _uiState.value = ProfileUiState(
                    phone = profile.phone,
                    name = profile.name,
                    birthEpochDay = profile.birthEpochDay,
                    smsNotificationsEnabled = profile.smsNotificationsEnabled,
                    loyaltyCode = profile.loyaltyCode
                )
            }
        }
    }

    fun onNameChanged(name: String) {
        val current = _uiState.value
        _uiState.value = current.copy(name = name)
    }

    fun onBirthDateChanged(epochDay: Long) {
        val current = _uiState.value
        _uiState.value = current.copy(birthEpochDay = epochDay)
    }

    fun onSmsNotificationsChanged(enabled: Boolean) {
        val current = _uiState.value
        _uiState.value = current.copy(smsNotificationsEnabled = enabled)
    }

    fun onSaveClicked() {
        val state = _uiState.value
        val birth = state.birthEpochDay ?: return
        viewModelScope.launch {
            updateProfileUseCase(
                name = state.name,
                birthEpochDay = birth,
                smsNotificationsEnabled = state.smsNotificationsEnabled
            )
        }
    }

    fun onLogoutClicked() {
        viewModelScope.launch {
            logoutUseCase()
            _loggedOut.value = true
        }
    }

    fun onDeleteAccountClicked() {
        viewModelScope.launch {
            deleteAccountUseCase()
            _loggedOut.value = true
        }
    }

    fun onLogoutHandled() {
        _loggedOut.value = false
    }
}
