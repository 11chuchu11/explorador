package com.practica.explorador_este_si.ui.screens.CharacterListScreen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.practica.explorador_este_si.data.models.Character
import com.practica.explorador_este_si.data.repositories.RickAndMortyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CharacterListViewModel(application: Application): AndroidViewModel(application ) {

    private val repository = RickAndMortyRepository()

    private val _listUiState = MutableStateFlow(CharacterListUiState())
    val characterListUiState = _listUiState.asStateFlow()

    suspend fun loadCharacters(){

        _listUiState.update { it.copy(loading = true) }
        try {
            val responseData = repository.getCharacters()
            _listUiState.update { it.copy(charactersList = responseData.results) }
        }catch (exception: Exception){
            _listUiState.update { it.copy(error = "Ocurrio un error en la carga") }
        }
        finally{
            _listUiState.update { it.copy(loading = false) }
        }
    }

}

data class CharacterListUiState (
    val charactersList: List<Character> = emptyList(),
    val loading: Boolean= false,
    val error: String = ""
)