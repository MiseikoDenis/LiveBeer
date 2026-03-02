package com.fizitdev.livebeer.presentation.info

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fizitdev.livebeer.domain.model.InfoItem
import com.fizitdev.livebeer.domain.usecase.GetNewsUseCase
import com.fizitdev.livebeer.domain.usecase.GetPromotionsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class InfoTab {
    PROMOTIONS,
    NEWS
}

data class InfoUiState(
    val selectedTab: InfoTab = InfoTab.PROMOTIONS,
    val promotions: List<InfoItem> = emptyList(),
    val news: List<InfoItem> = emptyList(),
    val isLoading: Boolean = true,
    val selectedItem: InfoItem? = null,
    val selectedItemTab: InfoTab? = null
)

class InfoViewModel @Inject constructor(
    private val getPromotionsUseCase: GetPromotionsUseCase,
    private val getNewsUseCase: GetNewsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(InfoUiState())
    val uiState: StateFlow<InfoUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val promotions = getPromotionsUseCase()
            val news = getNewsUseCase()
            _uiState.value = _uiState.value.copy(
                promotions = promotions,
                news = news,
                isLoading = false
            )
        }
    }

    fun onTabSelected(tab: InfoTab) {
        _uiState.value = _uiState.value.copy(selectedTab = tab)
    }

    fun onItemSelected(item: InfoItem, tab: InfoTab) {
        _uiState.value = _uiState.value.copy(
            selectedItem = item,
            selectedItemTab = tab
        )
    }

    fun onDetailClosed() {
        _uiState.value = _uiState.value.copy(
            selectedItem = null,
            selectedItemTab = null
        )
    }
}
