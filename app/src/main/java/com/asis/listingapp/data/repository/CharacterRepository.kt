package com.asis.listingapp.data.repository

import com.asis.listingapp.data.mapper.toCharacterList
import com.asis.listingapp.data.remote.RickAndMortyApi
import com.asis.listingapp.domain.model.Character
import com.asis.listingapp.data.mapper.toCharacter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CharacterRepository @Inject constructor(
    private val api: RickAndMortyApi
){
    suspend fun getCharacters(page:Int): List<Character>{
        val response=api.getCharacter(page)
        return response.results.toCharacterList()
    }

    suspend fun getCharacterById(id:Int):Character{
        return api.getCharacterById(id).toCharacter()
    }

}
