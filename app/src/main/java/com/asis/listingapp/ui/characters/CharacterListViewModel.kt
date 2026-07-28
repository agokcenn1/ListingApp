package com.asis.listingapp.ui.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.asis.listingapp.data.repository.CharacterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterListViewModel @Inject constructor(
    private val repository: CharacterRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharacterListUiState>(
        CharacterListUiState.Loading
    )

    val uiState: StateFlow<CharacterListUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            _uiState.value = CharacterListUiState.Loading

            try {
                val characters = repository.getCharacters(page = 1)
                _uiState.value = CharacterListUiState.Success(characters)
            } catch (e: Exception) {
                _uiState.value = CharacterListUiState.Error(
                    message = e.message ?: "Bilinmeyen bir hata oluştu"
                )
            }
        }
    }
}
