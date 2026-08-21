package com.practica.explorador_este_si.ui.screens.favourites

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FavoritesRoute(onCharacterClick: (id: Long) -> Unit) {
    val favoritesViewModel: FavoritesViewModel = viewModel()
    val favoritesUiState by favoritesViewModel.favoritesUiState.collectAsState()

    FavoritesScreen(
        favoritesList = favoritesUiState.favoritesList,
        onCharacterClick = onCharacterClick
    )
}
