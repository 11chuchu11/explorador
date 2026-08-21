package com.practica.explorador_este_si.ui.screens.CharacterListScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.practica.explorador_este_si.data.models.Character
import com.practica.explorador_este_si.ui.screens.CharacterListScreen.components.CharacterItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    isLoading: Boolean,
    charactersList: List<Character>,
    error: String,
    onCharacterClick: (id: Long) -> Unit,
    onViewFavourites: () -> Unit
) {

    Scaffold(topBar = { TopAppBar(title = { Text("Listado de Personaje") }) }) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            if (isLoading) {
                CircularProgressIndicator()
            } else {
                if (error != "") {
                    Text(text = error)
                } else {
                    LazyColumn() {
                        items(charactersList) { character ->
                            CharacterItem(character, onCharacterClick)
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Button(onClick = onViewFavourites) {
                        Text("Ver favoritos")
                    }
                }
            }
        }
    }
}