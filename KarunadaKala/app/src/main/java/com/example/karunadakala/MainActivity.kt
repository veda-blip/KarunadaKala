package com.example.karunadakala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.karunadakala.ui.theme.ArtExplorerScreen
import com.example.karunadakala.ui.theme.ArtisanProfileScreen
import com.example.karunadakala.ui.theme.WelcomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var screenState by remember { mutableIntStateOf(0) }
            var selectedArt by remember { mutableStateOf<ArtForm?>(null) }

            when (screenState) {
                0 -> WelcomeScreen(onEnterApp = { screenState = 1 })
                1 -> ArtExplorerScreen(onArtClick = { art ->
                    selectedArt = art
                    screenState = 2
                })
                2 -> ArtisanProfileScreen(art = selectedArt!!, onBack = { screenState = 1 })
            }
        }
    }
}