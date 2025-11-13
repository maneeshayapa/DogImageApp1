package com.example.dogimageapp1.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogimageapp1.model.DogResponse
import com.example.dogimageapp1.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class UiState(
    val isLoading: Boolean = false,
    val imageList: List<String> = emptyList()
)

class DogViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    init {
        fetchDogImages()
    }

    private fun fetchDogImages() {
        viewModelScope.launch {
            _uiState.value = UiState(isLoading = true)
            try {
                val response: DogResponse = RetrofitClient.api.getDogImages()
                _uiState.value = UiState(isLoading = false, imageList = response.message)
            } catch (e: Exception) {
                _uiState.value = UiState(isLoading = false)
            }
        }
    }
}
