package com.practica.explorador_este_si.data.repositories

import com.practica.explorador_este_si.data.models.Character
import com.practica.explorador_este_si.data.models.Response
import com.practica.explorador_este_si.data.retrofit.RetrofitClient
import com.practica.explorador_este_si.data.retrofit.services.RickAndMortyService

class RickAndMortyRepository {

    private val client = RetrofitClient.getInstance().create(RickAndMortyService::class.java)

    suspend fun getCharacters(): Response {
        return client.getCharactersList()
    }

    suspend fun getCharacterById(id: Long): Character {
        return client.getCharacter(id)
    }
}