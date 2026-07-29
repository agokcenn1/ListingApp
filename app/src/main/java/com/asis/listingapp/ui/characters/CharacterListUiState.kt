package com.asis.listingapp.ui.characters

import com.asis.listingapp.domain.model.Character

sealed interface CharacterListUiState{
    data object Loading: CharacterListUiState

    data class Success(
        val characters: List<Character>,
        val isLoadingMore: Boolean=false,
        val endReached: Boolean=false
    ): CharacterListUiState

    data class Error(
        val message:String
    ): CharacterListUiState
}

