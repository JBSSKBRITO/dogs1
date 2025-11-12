package com.example.dog1


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {

    var uiState = androidx.compose.runtime.mutableStateOf(DogUiState())
        private set

    init {
        fetchDogImages()
    }

    private fun fetchDogImages() {
        uiState.value = uiState.value.copy(isLoading = true)

        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getDogImages()
                uiState.value = DogUiState(
                    isLoading = false,
                    images = response.message
                )
            } catch (e: Exception) {
                uiState.value = DogUiState(isLoading = false)
            }
        }
    }
}
