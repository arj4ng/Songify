package de.syntax_institut.musicapp.ui.components

// Holt Nachtmodus für Preview
import android.content.res.Configuration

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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size

// Baut Innenabstand
import androidx.compose.foundation.layout.padding

// Baut scrollbare Liste
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

// Baut scrollbares Gitter
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems

// Macht runde Ecken für Bilder
import androidx.compose.foundation.shape.RoundedCornerShape

// Macht Songs klickbar
import androidx.compose.foundation.clickable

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
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface

// Baut Icon Schaltfläche
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

// Baut sichtbaren Text
import androidx.compose.material3.Text

// Holt Drei Punkte Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow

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
import androidx.compose.foundation.background

// Setzt Textschnitt
import androidx.compose.ui.text.font.FontWeight

// Kürzt langen Text
import androidx.compose.ui.text.style.TextOverflow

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
fun HomeScreen(
    viewModel: MusicViewModel,
    onOpenProfile: () -> Unit,
    onOpenSong: (Song) -> Unit
) {
    // liest Songs automatisch aus ViewModel
    val songs by viewModel.songs.collectAsState()

    // liest aktuellen Song für Mini Player
    val currentSong by viewModel.currentSong.collectAsState()

    // merkt aktuelle Ansicht
    var isGridView by remember { mutableStateOf(false) }

    // zeigt Inhalt auf voller Fläche
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // TODO: ┏━ TASK #2.2 | #614
        // TODO: ┗━ Home / Profil Screens

        // zeigt Titel und Profil Navigation
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Songs",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Button(
                onClick = onOpenProfile
            ) {
                Text(text = "Profil")
            }
        }

        // wechselt zwischen Liste und Gitter
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    isGridView = false
                }
            ) {
                Text(text = "Liste")
            }

            Button(
                onClick = {
                    isGridView = true
                }
            ) {
                Text(text = "Gitter")
            }
        }

        // zeigt gewählte Ansicht aus ViewModel
        if (isGridView) {
            SongGrid(
                songs = songs,
                onOpenSong = { song ->
                    viewModel.setCurrentSong(song)
                    onOpenSong(song)
                },
                onDeleteSong = { songId ->
                    viewModel.removeSong(songId = songId)
                }
            )
        } else {
            SongList(
                songs = songs,
                onOpenSong = { song ->
                    viewModel.setCurrentSong(song)
                    onOpenSong(song)
                },
                onDeleteSong = { songId ->
                    viewModel.removeSong(songId = songId)
                }
            )
        }

        // TODO: ┏━ TASK #3.5 | #622
        // TODO: ┗━ Bottom Play Composable

        // zeigt minimierten Player
        BottomPlayBar(
            song = currentSong,
            onOpenPlayer = {
                onOpenSong(currentSong)
            }
        )
    }
}


// TODO: ┏━ TASK #3.5 | #622
// TODO: ┗━ Bottom Play Composable

// baut minimierten Player
@Composable
fun BottomPlayBar(
    song: Song,
    onOpenPlayer: () -> Unit
) {
    // zeigt Mini Player als klickbare Leiste
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onOpenPlayer()
            },
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // zeigt kleines Cover
                Image(
                    painter = painterResource(id = song.imageResource),
                    contentDescription = song.title,
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )

                // zeigt Song Infos
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = song.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Text(
                        text = song.artist,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // zeigt Plus Aktion
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Hinzufügen",
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.size(30.dp)
                )

                // zeigt Play Aktion
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Abspielen",
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.size(38.dp)
                )
            }

            // zeigt kleinen Fortschritt
            LinearProgressIndicator(
                progress = { 0.2f },
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .fillMaxWidth()
                    .height(3.dp),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


// TODO: ┏━ TASK #1.4 | #607
// TODO: ┗━ In ViewModel Daten ändern

// baut scrollbare Song Liste
@Composable
fun SongList(
    songs: List<Song>,
    onOpenSong: (Song) -> Unit,
    onDeleteSong: (Int) -> Unit
) {
    // zeigt jeden Song als eigenen Eintrag
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(songs) { song ->
            SongListItem(
                song = song,
                onOpenSong = onOpenSong,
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
    onOpenSong: (Song) -> Unit,
    onDeleteSong: (Int) -> Unit
) {
    // merkt ob Menü offen ist
    var isMenuOpen by remember { mutableStateOf(false) }

    // zeigt Cover und Song Text nebeneinander
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onOpenSong(song)
            },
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
                color = MaterialTheme.colorScheme.onBackground
            )

            // zeigt Künstler und Album
            Text(
                text = "${song.artist} · ${song.album}",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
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
                color = MaterialTheme.colorScheme.onSurfaceVariant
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


// TODO: ┏━ TASK #1.5 | #608
// TODO: ┗━ Gridansicht

// baut scrollbares Song Gitter
@Composable
fun SongGrid(
    songs: List<Song>,
    onOpenSong: (Song) -> Unit,
    onDeleteSong: (Int) -> Unit
) {
    // zeigt Songs in zwei Spalten
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        gridItems(songs) { song ->
            SongGridItem(
                song = song,
                onOpenSong = onOpenSong,
                onDeleteSong = onDeleteSong
            )
        }
    }
}


// TODO: ┏━ TASK #1.5 | #608
// TODO: ┗━ Gridansicht

// baut einen Song im Gitter
@Composable
fun SongGridItem(
    song: Song,
    onOpenSong: (Song) -> Unit,
    onDeleteSong: (Int) -> Unit
) {
    // merkt ob Menü offen ist
    var isMenuOpen by remember { mutableStateOf(false) }

    // zeigt Cover und Song Daten untereinander
    Column(
        modifier = Modifier.clickable {
            onOpenSong(song)
        },
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // zeigt Cover quadratisch
        Image(
            painter = painterResource(id = song.imageResource),
            contentDescription = song.title,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )

        // zeigt Titel und Menü
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // zeigt Song Text
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                // zeigt Song Titel
                Text(
                    text = song.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // zeigt Künstler
                Text(
                    text = song.artist,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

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
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {
            SongList(
                songs = DataSource.songs,
                onOpenSong = {},
                onDeleteSong = {}
            )
        }
    }
}


// TODO: ┏━ TASK #3.5 | #622
// TODO: ┗━ Bottom Play Composable

// zeigt Vorschau vom Mini Player
@Preview(showBackground = true)
@Composable
fun BottomPlayBarPreview() {
    // zeigt Mini Player mit Beispiel Song
    MusicAppTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {
            BottomPlayBar(
                song = DataSource.songs[0],
                onOpenPlayer = {}
            )
        }
    }
}


// TODO: ┏━ TASK #2.5 | #617
// TODO: ┗━ Theme einstellen

// zeigt dunkle Vorschau von Song Liste
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun SongListDarkPreview() {
    // zeigt Liste im Nachtmodus
    MusicAppTheme(darkTheme = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {
            SongList(
                songs = DataSource.songs,
                onOpenSong = {},
                onDeleteSong = {}
            )
        }
    }
}


// TODO: ┏━ TASK #3.5 | #622
// TODO: ┗━ Bottom Play Composable

// zeigt dunkle Vorschau vom Mini Player
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun BottomPlayBarDarkPreview() {
    // zeigt Mini Player im Nachtmodus
    MusicAppTheme(darkTheme = true) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {
            BottomPlayBar(
                song = DataSource.songs[0],
                onOpenPlayer = {}
            )
        }
    }
}


// TODO: ┏━ TASK #1.5 | #608
// TODO: ┗━ Gridansicht

// zeigt Vorschau vom Song Gitter
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SongGridPreview() {
    // zeigt Gitter mit Beispiel Daten
    MusicAppTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {
            SongGrid(
                songs = DataSource.songs,
                onOpenSong = {},
                onDeleteSong = {}
            )
        }
    }
}


// TODO: ┏━ TASK #2.5 | #617
// TODO: ┗━ Theme einstellen

// zeigt dunkle Vorschau vom Song Gitter
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun SongGridDarkPreview() {
    // zeigt Gitter im Nachtmodus
    MusicAppTheme(darkTheme = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {
            SongGrid(
                songs = DataSource.songs,
                onOpenSong = {},
                onDeleteSong = {}
            )
        }
    }
}
