package com.practica.explorador_este_si.ui.screens.CharacterDetail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.practica.explorador_este_si.data.models.Character
import com.practica.explorador_este_si.data.repositories.FavoritesRepository
import com.practica.explorador_este_si.data.repositories.RickAndMortyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CharacterDetailViewModel(application: Application): AndroidViewModel(application) {

    private val respository = RickAndMortyRepository()
    private val favouriteRepository = FavoritesRepository(application)

    private val _uiState = MutableStateFlow(CharacterDetailUiState())
    val characterUiState = _uiState.asStateFlow()

    suspend fun getCharacter(id:Long) {
            _uiState.update { it.copy(loading = true) }
        try {
            val responseData = respository.getCharacterById(id)
            _uiState.update { it.copy(character = responseData) }

        }catch (exception: Exception){
            _uiState.update { it.copy(error = "Ocurrio un error en la carga") }
        }
        finally {
            _uiState.update { it.copy(loading = false) }
        }
    }

    suspend fun setFavourite(character: Character){
        favouriteRepository.toggleFavorite(character)
    }

     fun toggleFavourite(){
        val character = _uiState.value.character ?: return
        viewModelScope.launch {
            favouriteRepository.toggleFavorite(character)
        }
    }

}

data class CharacterDetailUiState (
    val character: Character? = null,
    val loading: Boolean= false,
    val error: String = ""
)