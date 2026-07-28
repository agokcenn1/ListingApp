package com.asis.listingapp.ui.characters

import com.asis.listingapp.domain.model.Character

sealed interface CharacterListUiState{
    data object Loading: CharacterListUiState

    data class Success(
        val characters: List<Character>
    ): CharacterListUiState

    data class Error(
        val message:String
    ): CharacterListUiState
}

