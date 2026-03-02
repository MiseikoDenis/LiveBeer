package com.fizitdev.livebeer.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.model.InfoItem
import com.fizitdev.livebeer.domain.usecase.GetLastLoginIsGuestUseCase
import com.fizitdev.livebeer.domain.usecase.GetProfileUseCase
import com.fizitdev.livebeer.domain.usecase.GetPromotionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val userName: String = "",
    val promotions: List<InfoItem> = emptyList(),
    val loyaltyCode: String? = null,
    val isGuest: Boolean = false,
    val isLoading: Boolean = true
)

class HomeViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val getPromotionsUseCase: GetPromotionsUseCase,
    private val getLastLoginIsGuestUseCase: GetLastLoginIsGuestUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val isGuest = getLastLoginIsGuestUseCase()
            if (isGuest) {
                _uiState.value = HomeUiState(isGuest = true, isLoading = false)
                return@launch
            }

            val profile = getProfileUseCase()
            val promotions = getPromotionsUseCase()
            _uiState.value = HomeUiState(
                userName = profile?.name.orEmpty(),
                promotions = promotions,
                loyaltyCode = profile?.loyaltyCode,
                isGuest = false,
                isLoading = false
            )
        }
    }
}
