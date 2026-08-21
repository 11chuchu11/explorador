package com.practica.explorador_este_si.ui.screens.CharacterListScreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CharacterListRoute (onCharacterClick: (id:Long) -> Unit,onViewFavourites: () -> Unit) {

    val viewModel: CharacterListViewModel = viewModel()
    val uiState by viewModel.characterListUiState.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.loadCharacters()
    }

    CharacterListScreen(isLoading = uiState.loading, charactersList = uiState.charactersList, error = uiState.error, onCharacterClick=onCharacterClick,onViewFavourites=onViewFavourites )
}