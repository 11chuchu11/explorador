package com.practica.explorador_este_si.ui.screens.CharacterDetail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.practica.explorador_este_si.data.models.Character

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(character: Character?, isLoading: Boolean,error: String, onToggleFavorite: () -> Unit = {}
) {

    Scaffold(topBar = { TopAppBar(title = { Text(if (isLoading) "Cargando Personaje" else "") }) }) {
        paddingValues ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)){
            if (isLoading || character == null) {
                CircularProgressIndicator()
            }
            else{
                if (error != ""){
                    Text(text = error)
                }else{
                    Column(modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {

                        AsyncImage(model = character.image, contentDescription = character.name)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(character.name)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("Estado ${character.status}")
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(onClick = onToggleFavorite) {
                            Text("Cambiar  favorito")
                        }
                    }
                }
            }
        }
    }

}