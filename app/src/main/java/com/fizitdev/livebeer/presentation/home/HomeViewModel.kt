package com.fizitdev.livebeer.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.usecase.GetContentUseCase
import com.fizitdev.livebeer.domain.usecase.GetLastLoginIsGuestUseCase
import com.fizitdev.livebeer.navigation.ScreenContentKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class HomeViewModel @Inject constructor(
    private val getContentUseCase: GetContentUseCase,
    private val getLastLoginIsGuestUseCase: GetLastLoginIsGuestUseCase
) : ViewModel() {

    private val _content = MutableStateFlow("")
    val content: StateFlow<String> = _content.asStateFlow()

    private val _isGuest = MutableStateFlow(false)
    val isGuest: StateFlow<Boolean> = _isGuest.asStateFlow()

    init {
        viewModelScope.launch {
            _content.value = getContentUseCase(ScreenContentKey.HOME)
        }
        viewModelScope.launch {
            _isGuest.value = getLastLoginIsGuestUseCase()
        }
    }
}
