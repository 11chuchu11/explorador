package com.practica.explorador_este_si

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.practica.explorador_este_si.navigator.AppNav
import com.practica.explorador_este_si.ui.screens.CharacterListScreen.CharacterListRoute
import com.practica.explorador_este_si.ui.theme.Explorador_este_siTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Explorador_este_siTheme {
                AppNav()
            }
        }
    }
}

