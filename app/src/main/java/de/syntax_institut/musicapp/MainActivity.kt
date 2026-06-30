package de.syntax_institut.musicapp

// app/src/main/java/de/syntax_institut/musicapp/MainActivity.kt
// MainActivity
//
// Created by Arjang Khademi on 29.06.2026
/*
  ╔════════════════════════════════════════════════════════╗
  ║  █████╗ ██████╗      ██╗ ██╗  ██╗ ███╗   ██╗  ██████╗  ║
  ║ ██╔══██╗██╔══██╗     ██║ ██║  ██║ ████╗  ██║ ██╔════╝  ║
  ║ ███████║██████╔╝     ██║ ███████║ ██╔██╗ ██║ ██║  ███╗ ║
  ║ ██╔══██║██╔══██╗██   ██║ ╚════██║ ██║╚██╗██║ ██║   ██║ ║
  ║ ██║  ██║██║  ██║╚█████╔╝      ██║ ██║ ╚████║ ╚██████╔╝ ║
  ║ ╚═╝  ╚═╝╚═╝  ╚═╝ ╚════╝       ╚═╝ ╚═╝  ╚═══╝  ╚═════╝  ║
  ╚═════════════════════════════════════════ [ DEV TAG ] ══╝
*/

// TODO: ╔══ [ MusicApp ] ═════╗
// TODO: ║   MainActivity.kt   ║
// TODO: ╚═════════════════════╝

// Startet Android Activity
import android.os.Bundle

// Holt Basis Klasse für Activity
import androidx.activity.ComponentActivity

// Gibt ViewModel an Activity
import androidx.activity.viewModels

// Baut Compose Inhalt
import androidx.activity.compose.setContent

// Nutzt ganze Bildschirmfläche
import androidx.activity.enableEdgeToEdge

// Holt App Start Navigation
import de.syntax_institut.musicapp.ui.navigation.AppStart

// Holt ViewModel für Songs
import de.syntax_institut.musicapp.ui.MusicViewModel

// Holt App Theme
import de.syntax_institut.musicapp.ui.theme.MusicAppTheme

class MainActivity : ComponentActivity() {
    // TODO: ┏━ TASK #1.3 | #606
    // TODO: ┗━ Listenansicht

    // hält ViewModel für Song Daten
    private val viewModel: MusicViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicAppTheme {
                // TODO: ┏━ TASK #2.3 | #615
                // TODO: ┗━ Navigation

                // startet Navigation der App
                AppStart(viewModel = viewModel)
            }
        }
    }
}
