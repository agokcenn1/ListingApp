package com.asis.listingapp.ui.detail

import androidx.lifecycle.SavedStateHandle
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
class CharacterDetailViewModel @Inject constructor(
    private val repository: CharacterRepository,
    savedStateHandle: SavedStateHandle
): ViewModel(){
    private val characterId:Int = checkNotNull(savedStateHandle["id"])
    private val _uiState= MutableStateFlow<CharacterDetailUiState>(
        CharacterDetailUiState.Loading
    )
    val uiState: StateFlow<CharacterDetailUiState> = _uiState.asStateFlow()

    init{
        loadCharacter()
    }

    private fun loadCharacter(){
        viewModelScope.launch {
            _uiState.value= CharacterDetailUiState.Loading
            try {
                val character =repository.getCharacterById(characterId)
                _uiState.value = CharacterDetailUiState.Success(character)
            }
            catch(e: Exception){
                _uiState.value= CharacterDetailUiState.Error(
                    e.message?:"Karakter yüklenemedi"
                )
            }
        }
    }
}