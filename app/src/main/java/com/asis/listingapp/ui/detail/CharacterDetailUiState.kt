package com.asis.listingapp.ui.detail

import com.asis.listingapp.domain.model.Character

sealed interface CharacterDetailUiState {
    data object Loading : CharacterDetailUiState
    data class Success(val character: Character) : CharacterDetailUiState
    data class Error(val message: String) : CharacterDetailUiState
}
