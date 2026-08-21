package com.practica.explorador_este_si.ui.screens.CharacterDetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CharacterDetailRoute(id:Long) {

    val viewModel: CharacterDetailViewModel = viewModel()
    val uiState by viewModel.characterUiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getCharacter(id)
    }

    CharacterDetailScreen(character = uiState.character, isLoading = uiState.loading, error=uiState.error, onToggleFavorite = viewModel::toggleFavourite)

}