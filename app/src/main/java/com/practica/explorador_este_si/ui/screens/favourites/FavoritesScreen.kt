package com.practica.explorador_este_si.ui.screens.favourites

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.practica.explorador_este_si.data.models.Character
import com.practica.explorador_este_si.ui.screens.CharacterListScreen.components.CharacterItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    favoritesList: List<Character>,
    onCharacterClick: (id: Long) -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Personajes favoritos") }) }) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            if (favoritesList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Todavía no marcaste ningún personaje como favorito.",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(favoritesList) { character -> CharacterItem(character, onCharacterClick) }
                }
            }
        }
    }
}
