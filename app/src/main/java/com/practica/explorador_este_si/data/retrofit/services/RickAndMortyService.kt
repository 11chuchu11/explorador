package com.practica.explorador_este_si.data.retrofit.services

import com.practica.explorador_este_si.data.models.Character
import com.practica.explorador_este_si.data.models.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyService {
    @GET("character")
    suspend fun getCharactersList(): Response

    @GET("character/{id}")
    suspend fun getCharacter(@Path("id") id: Long): Character

}

