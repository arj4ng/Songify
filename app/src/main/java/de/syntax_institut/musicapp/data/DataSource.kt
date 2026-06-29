package de.syntax_institut.musicapp.data

// app/src/main/java/de/syntax_institut/musicapp/data/DataSource.kt
// DataSource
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

// TODO: ╔══ [ MusicApp ] ═══╗
// TODO: ║   DataSource.kt   ║
// TODO: ╚═══════════════════╝

import de.syntax_institut.musicapp.R


// TODO: ┏━ TASK #1.1 | #604
// TODO: ┗━ Song Model

// sammelt Objekt erste Song Daten
object DataSource {
    // Liste für Song Ansichten
    val songs = listOf(
        // Rock Klassiker für Startliste
        Song(
            id = 1,
            title = "Stairway to Heaven",
            artist = "Led Zeppelin",
            album = "Led Zeppelin IV",
            duration = "8:02",
            genre = "Rock",
            imageResource = R.drawable.stairway_to_heaven
        ),

        // Pop Song für gemischte Liste
        Song(
            id = 2,
            title = "Billie Jean",
            artist = "Michael Jackson",
            album = "Thriller",
            duration = "4:54",
            genre = "Pop",
            imageResource = R.drawable.billie_jean
        ),

        // Langer Rock Song für Player
        Song(
            id = 3,
            title = "Bohemian Rhapsody",
            artist = "Queen",
            album = "A Night at the Opera",
            duration = "5:55",
            genre = "Rock",
            imageResource = R.drawable.bohemian_rhapsody
        ),

        // Hip Hop Song für Suche
        Song(
            id = 4,
            title = "Lose Yourself",
            artist = "Eminem",
            album = "8 Mile",
            duration = "5:26",
            genre = "Hip Hop",
            imageResource = R.drawable.lose_yourself
        ),

        // Moderner Pop Song für Profil
        Song(
            id = 5,
            title = "Blinding Lights",
            artist = "The Weeknd",
            album = "After Hours",
            duration = "3:20",
            genre = "Pop",
            imageResource = R.drawable.blinding_lights
        )
    )
}
