package com.addonmusic.tv

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface UiState {
    object Idle : UiState
    object Loading : UiState
    data class Success(val items: List<MetaPreview>) : UiState
    data class Error(val message: String) : UiState
}

class AddonViewModel(
    private val client: AddonClient = AddonClient()
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun loadCatalog(manifestUrl: String, type: String, catalogId: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val metas = client.fetchCatalog(manifestUrl, type, catalogId)
                _uiState.value = UiState.Success(metas)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "Failed to load catalog")
            }
        }
    }
}
