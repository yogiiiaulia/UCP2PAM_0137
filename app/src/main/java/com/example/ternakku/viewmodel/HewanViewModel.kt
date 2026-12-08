
package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HewanUiState(
    val isLoading: Boolean = false,
    val hewanList: List<Hewan> = emptyList(),
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class HewanViewModel : ViewModel() {

    private val repository = HewanRepository()

    private val _uiState = MutableStateFlow(HewanUiState())
    val uiState = _uiState.asStateFlow()

    fun loadHewan(token: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val data = repository.getHewan("Bearer $token")

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    hewanList = data
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Gagal mengambil data"
                )
            }
        }
    }

    fun simpanHewan(
        token: String,
        id: Int?,
        request: HewanRequest
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {
                val message = if (id == null) {
                    repository.tambahHewan("Bearer $token", request)
                } else {
                    repository.editHewan("Bearer $token", id, request)
                }

                val data = repository.getHewan("Bearer $token")

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    hewanList = data,
                    successMessage = message
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Gagal menyimpan data"
                )
            }
        }
    }

    fun hapusHewan(token: String, id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {
                val message = repository.hapusHewan("Bearer $token", id)
                val data = repository.getHewan("Bearer $token")

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    hewanList = data,
                    successMessage = message
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Gagal menghapus data"
                )
            }
        }
    }

    fun clearFeedback() {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
    }
}
