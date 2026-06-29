package de.syntax_institut.musicapp.data

// app/src/main/java/de/syntax_institut/musicapp/data/Song.kt
// Song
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

// TODO: ╔══ [ MusicApp ] ══╗
// TODO: ║      Song.kt     ║
// TODO: ╚══════════════════╝


// TODO: ┏━ TASK #1.1 | #604
// TODO: ┗━ Song Model

// Hier beschreibt Klasse einen Song
data class Song(
    // Eindeutige Nummer vom Song
    val id: Int,

    // Sichtbarer Song Titel
    val title: String,

    // Name von Künstler oder Band
    val artist: String,

    // Album vom Song
    val album: String,

    // Länge vom Song
    val duration: String,

    // Musikrichtung vom Song
    val genre: String,

    // Bild für Song Anzeige
    val imageResource: Int
)
