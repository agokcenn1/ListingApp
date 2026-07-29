package com.asis.listingapp.data.repository

import com.asis.listingapp.data.mapper.toCharacterList
import com.asis.listingapp.data.remote.RickAndMortyApi
import com.asis.listingapp.domain.model.Character
import com.asis.listingapp.data.mapper.toCharacter
import com.asis.listingapp.data.remote.dto.CharacterDto
import com.asis.listingapp.domain.model.CharactersPage
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CharacterRepository @Inject constructor(
    private val api: RickAndMortyApi
){
    suspend fun getCharacters(page:Int): CharactersPage{
        val response=api.getCharacter(page)
        return CharactersPage(
            characters=response.results.toCharacterList(),
            hasNextPage = response.info.next!=null
        )
    }

    suspend fun getCharacterById(id:Int):Character{
        return api.getCharacterById(id).toCharacter()
    }

}
