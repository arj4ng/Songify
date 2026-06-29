package de.syntax_institut.musicapp.ui.components

// app/src/main/java/de/syntax_institut/musicapp/ui/components/SongListComponents.kt
// SongListComponents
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

// TODO: ╔══ [ MusicApp ] ════════════╗
// TODO: ║   SongListComponents.kt    ║
// TODO: ╚════════════════════════════╝

// Baut Abstände für UI
import androidx.compose.foundation.layout.Arrangement

// Baut Boxen und Reihen
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

// Baut volle Breite und Größe
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size

// Baut Innenabstand
import androidx.compose.foundation.layout.padding

// Baut scrollbare Liste
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

// Macht runde Ecken für Bilder
import androidx.compose.foundation.shape.RoundedCornerShape

// Zeigt Bilder an
import androidx.compose.foundation.Image

// Holt Bild aus Drawable
import androidx.compose.ui.res.painterResource

// Zeigt Preview in Android Studio
import androidx.compose.ui.tooling.preview.Preview

// Schneidet Cover sauber zu
import androidx.compose.ui.draw.clip

// Setzt Bild Zuschnitt
import androidx.compose.ui.layout.ContentScale

// Baut Menü Einträge
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem

// Baut Icon Schaltfläche
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

// Baut sichtbaren Text
import androidx.compose.material3.Text

// Holt Drei Punkte Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert

// Gibt Composable Funktion frei
import androidx.compose.runtime.Composable

// Liest StateFlow als State
import androidx.compose.runtime.collectAsState

// Holt Wert aus State
import androidx.compose.runtime.getValue

// Speichert Zustand in Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

// Ändert Wert in State
import androidx.compose.runtime.setValue

// Setzt Ausrichtung
import androidx.compose.ui.Alignment

// Setzt Modifier für UI Elemente
import androidx.compose.ui.Modifier

// Setzt Textfarbe
import androidx.compose.ui.graphics.Color

// Setzt Textschnitt
import androidx.compose.ui.text.font.FontWeight

// Setzt feste Größen
import androidx.compose.ui.unit.dp

// Setzt Schriftgröße
import androidx.compose.ui.unit.sp

// Holt Beispiel Songs für Preview
import de.syntax_institut.musicapp.data.DataSource

// Holt Song Datenmodell
import de.syntax_institut.musicapp.data.Song

// Holt ViewModel für Song Liste
import de.syntax_institut.musicapp.ui.MusicViewModel

// Holt App Theme für Preview
import de.syntax_institut.musicapp.ui.theme.MusicAppTheme


// TODO: ┏━ TASK #1.3 | #606
// TODO: ┗━ Listenansicht

// baut Startseite mit Song Liste
@Composable
fun HomeScreen(viewModel: MusicViewModel) {
    // liest Songs automatisch aus ViewModel
    val songs by viewModel.songs.collectAsState()

    // zeigt Inhalt auf voller Fläche
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // zeigt Titel für Liste
        Text(
            text = "Songs",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF111111)
        )

        // zeigt Liste aus ViewModel
        SongList(
            songs = songs,
            onDeleteSong = { songId ->
                viewModel.removeSong(songId = songId)
            }
        )
    }
}


// TODO: ┏━ TASK #1.4 | #607
// TODO: ┗━ In ViewModel Daten ändern

// baut scrollbare Song Liste
@Composable
fun SongList(
    songs: List<Song>,
    onDeleteSong: (Int) -> Unit
) {
    // zeigt jeden Song als eigenen Eintrag
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(songs) { song ->
            SongListItem(
                song = song,
                onDeleteSong = onDeleteSong
            )
        }
    }
}


// TODO: ┏━ TASK #1.4 | #607
// TODO: ┗━ In ViewModel Daten ändern

// baut einen Song Eintrag
@Composable
fun SongListItem(
    song: Song,
    onDeleteSong: (Int) -> Unit
) {
    // merkt ob Menü offen ist
    var isMenuOpen by remember { mutableStateOf(false) }

    // zeigt Cover und Song Text nebeneinander
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // zeigt Cover vom Song
        Image(
            painter = painterResource(id = song.imageResource),
            contentDescription = song.title,
            modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )

        // zeigt Song Infos
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // zeigt Song Titel
            Text(
                text = song.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF111111)
            )

            // zeigt Künstler und Album
            Text(
                text = "${song.artist} · ${song.album}",
                fontSize = 14.sp,
                color = Color(0xFF777777)
            )
        }

        // zeigt Länge und Menü Aktion
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // zeigt Song Länge
            Text(
                text = song.duration,
                fontSize = 14.sp,
                color = Color(0xFF777777)
            )

            // öffnet Menü bei Klick
            IconButton(
                onClick = {
                    isMenuOpen = true
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.MoreVert,
                    contentDescription = "Mehr Optionen"
                )
            }

            // zeigt Menü Aktionen
            DropdownMenu(
                expanded = isMenuOpen,
                onDismissRequest = {
                    isMenuOpen = false
                }
            ) {
                // löscht Song über Menü
                DropdownMenuItem(
                    text = {
                        Text(text = "Löschen")
                    },
                    onClick = {
                        isMenuOpen = false
                        onDeleteSong(song.id)
                    }
                )
            }
        }
    }
}


// TODO: ┏━ TASK #1.3 | #606
// TODO: ┗━ Listenansicht

// zeigt Vorschau von Song Liste
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SongListPreview() {
    // zeigt Liste mit Beispiel Daten
    MusicAppTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            SongList(
                songs = DataSource.songs,
                onDeleteSong = {}
            )
        }
    }
}
