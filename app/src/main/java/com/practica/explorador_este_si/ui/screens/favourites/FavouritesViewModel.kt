package com.practica.explorador_este_si.ui.screens.favourites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.practica.explorador_este_si.data.models.Character
import com.practica.explorador_este_si.data.repositories.FavoritesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {

    private val favoritesRepository = FavoritesRepository(application)

    val favoritesUiState: StateFlow<FavoritesUiState> = favoritesRepository.favorites
        .map { FavoritesUiState(favoritesList = it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), FavoritesUiState())

}

data class FavoritesUiState(
    val favoritesList: List<Character> = emptyList()
)
