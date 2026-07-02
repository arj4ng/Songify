package de.syntax_institut.musicapp.ui

// app/src/main/java/de/syntax_institut/musicapp/ui/PlayViewModel.kt
// PlayViewModel
//
// Created by Arjang Khademi on 02.07.2026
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
// TODO: ║   PlayViewModel.kt  ║
// TODO: ╚═════════════════════╝

// Holt SavedState für Navigation
import androidx.lifecycle.SavedStateHandle

// Holt Basis Klasse für ViewModel
import androidx.lifecycle.ViewModel

// Holt Song Modell
import de.syntax_institut.musicapp.data.Song

// Holt Player Route
import de.syntax_institut.musicapp.ui.navigation.PlayerRoute

// Liest Route aus SavedState
import androidx.navigation.toRoute


// TODO: ┏━ TASK #3.3 | #618
// TODO: ┗━ Navigation zum Play Screen

// trennt Player Daten von Screen
class PlayViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {
    // liest Route aus Navigation
    private val playerRoute = savedStateHandle.toRoute<PlayerRoute>()

    // stellt Song für Player bereit
    val song = Song(
        id = playerRoute.id,
        title = playerRoute.title,
        artist = playerRoute.artist,
        album = playerRoute.album,
        duration = playerRoute.duration,
        genre = playerRoute.genre,
        imageResource = playerRoute.imageResource
    )
}
