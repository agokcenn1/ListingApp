package com.asis.listingapp.data.remote

import com.asis.listingapp.data.remote.dto.CharacterDto
import com.asis.listingapp.data.remote.dto.CharactersResponseDto

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi{

    @GET("character")
    suspend fun getCharacter(
        @Query("page")page:Int
    ): CharactersResponseDto


    @GET("character/{id}")
    suspend fun getCharacterById(
        @Path("id")id:Int
    ): CharacterDto

    companion object{
        const val BASE_URL="https://rickandmortyapi.com/api/"
    }
}
