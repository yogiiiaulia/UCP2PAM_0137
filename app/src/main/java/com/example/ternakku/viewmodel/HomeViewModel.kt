
package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = false,
    val hewanList: List<Hewan> = emptyList(),
    val errorMessage: String? = null
)

class HomeViewModel : ViewModel() {

    private val repository = HewanRepository()

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun loadHewan(token: String) {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isLoading = true)

            try {
                val data = repository.getHewan(token)

                _uiState.value = HomeUiState(
                    isLoading = false,
                    hewanList = data
                )
            } catch (e: Exception) {
                _uiState.value = HomeUiState(
                    isLoading = false,
                    errorMessage = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }
}
