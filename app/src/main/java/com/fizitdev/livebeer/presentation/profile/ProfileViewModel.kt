package com.fizitdev.livebeer.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.usecase.GetContentUseCase
import com.fizitdev.livebeer.domain.usecase.GetLastLoginIsGuestUseCase
import com.fizitdev.livebeer.domain.usecase.LogoutUseCase
import com.fizitdev.livebeer.navigation.ScreenContentKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class ProfileViewModel @Inject constructor(
    private val getContentUseCase: GetContentUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val getLastLoginIsGuestUseCase: GetLastLoginIsGuestUseCase
) : ViewModel() {

    private val _content = MutableStateFlow("")
    val content: StateFlow<String> = _content.asStateFlow()

    private val _loggedOut = MutableStateFlow(false)
    val loggedOut: StateFlow<Boolean> = _loggedOut.asStateFlow()

    private val _isGuest = MutableStateFlow(false)
    val isGuest: StateFlow<Boolean> = _isGuest.asStateFlow()

    init {
        viewModelScope.launch {
            _content.value = getContentUseCase(ScreenContentKey.PROFILE)
        }
        viewModelScope.launch {
            _isGuest.value = getLastLoginIsGuestUseCase()
        }
    }

    fun onLogoutClicked() {
        viewModelScope.launch {
            logoutUseCase()
            _loggedOut.value = true
        }
    }

    fun onLogoutHandled() {
        _loggedOut.value = false
    }
}
