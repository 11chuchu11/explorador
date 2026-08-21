package com.practica.explorador_este_si.data.repositories

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import com.practica.explorador_este_si.data.models.Character

private val Context.favoritesDataStore by preferencesDataStore(name = "favorites")

class FavoritesRepository (context: Context){

    private val appContext = context.applicationContext
    private val gson = Gson()
    private val favoritesKey = stringPreferencesKey("favorite_characters")
    private val favoritesListType = object : TypeToken<List<Character>>() {}.type

    val favorites: Flow<List<Character>> = appContext.favoritesDataStore.data.map { preferences ->
        preferences[favoritesKey]?.let { gson.fromJson<List<Character>>(it, favoritesListType) } ?: emptyList()
    }

    suspend fun toggleFavorite(character: Character) {
        appContext.favoritesDataStore.edit { preferences ->
            val current: List<Character> = preferences[favoritesKey]
                ?.let { gson.fromJson<List<Character>>(it, favoritesListType) }
                ?: emptyList()

            val updated = if (current.any { it.id == character.id }) {
                current.filterNot { it.id == character.id }
            } else {
                current + character
            }

            preferences[favoritesKey] = gson.toJson(updated)
        }
    }

}