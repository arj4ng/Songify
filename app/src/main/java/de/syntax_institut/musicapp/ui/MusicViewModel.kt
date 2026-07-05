package de.syntax_institut.musicapp.ui

// app/src/main/java/de/syntax_institut/musicapp/ui/MusicViewModel.kt
// MusicViewModel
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

// TODO: ╔══ [ MusicApp ] ═══════╗
// TODO: ║   MusicViewModel.kt   ║
// TODO: ╚═══════════════════════╝

// Basis Klasse für ViewModel
import androidx.lifecycle.ViewModel

// feste Song Daten
import de.syntax_institut.musicapp.data.DataSource

// Song Modell
import de.syntax_institut.musicapp.data.Song

// veränderbaren UI Zustand
import kotlinx.coroutines.flow.MutableStateFlow

// lesbaren UI Zustand
import kotlinx.coroutines.flow.StateFlow

// Versteckt veränderbaren Zustand nach außen
import kotlinx.coroutines.flow.asStateFlow


// TODO: ┏━ TASK #1.2 | #605
// TODO: ┗━ ViewModel

// trennt ViewModel Daten von UI
class MusicViewModel : ViewModel() {
    // darf nur ViewModel Song Liste ändern
    private val _songs = MutableStateFlow(DataSource.songs)

    // liest UI Song Liste
    val songs: StateFlow<List<Song>> = _songs.asStateFlow()

    // TODO: ┏━ TASK #3.5 | #622
    // TODO: ┗━ Bottom Play Composable

    // darf nur ViewModel aktuellen Song ändern
    private val _currentSong = MutableStateFlow(DataSource.songs.first())

    // liest UI aktuellen Song
    val currentSong: StateFlow<Song> = _currentSong.asStateFlow()


    // TODO: ┏━ TASK #1.4 | #607
    // TODO: ┗━ In ViewModel Daten ändern

    // löscht Song aus Liste
    fun removeSong(songId: Int) {
        _songs.value = _songs.value.filter { song ->
            song.id != songId
        }
    }


    // TODO: ┏━ TASK #3.5 | #622
    // TODO: ┗━ Bottom Play Composable

    // setzt aktuellen Song für Mini Player
    fun setCurrentSong(song: Song) {
        _currentSong.value = song
    }
}
