package de.syntax_institut.musicapp.ui.screens

// app/src/main/java/de/syntax_institut/musicapp/ui/screens/SearchScreen.kt
// SearchScreen
//
// Created by Arjang Khademi on 05.07.2026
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
// TODO: ║   SearchScreen.kt   ║
// TODO: ╚═════════════════════╝

// Holt Nachtmodus für Preview
import android.content.res.Configuration

// Baut Hintergründe und Bilder
import androidx.compose.foundation.Image
import androidx.compose.foundation.background

// Baut Layout
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

// Baut Größen und Abstände
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding

// Baut Grid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

// Macht Ecken rund
import androidx.compose.foundation.shape.RoundedCornerShape

// Holt Icons
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search

// Baut Material Elemente
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text

// Gibt Composable frei
import androidx.compose.runtime.Composable

// Speichert Suchtext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

// Schneidet Cover zu
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

// Setzt Bild Zuschnitt
import androidx.compose.ui.layout.ContentScale

// Holt Bild aus Drawable
import androidx.compose.ui.res.painterResource

// Zeigt Preview
import androidx.compose.ui.tooling.preview.Preview

// Setzt Text Style
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Holt Song Daten
import de.syntax_institut.musicapp.data.DataSource
import de.syntax_institut.musicapp.data.Song

// Holt App Theme
import de.syntax_institut.musicapp.ui.theme.MusicAppTheme


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// baut Suchscreen
@Composable
fun SearchScreen() {
    // merkt Suchtext
    var searchText by remember { mutableStateOf("") }

    // filtert Songs nach Eingabe
    val filteredSongs = DataSource.songs.filter { song ->
        song.title.contains(searchText, ignoreCase = true) ||
            song.artist.contains(searchText, ignoreCase = true) ||
            song.album.contains(searchText, ignoreCase = true) ||
            song.genre.contains(searchText, ignoreCase = true)
    }

    // zeigt Suchseite
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // zeigt Seitentitel
        Text(
            text = "Suche",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        // zeigt Texteingabe
        OutlinedTextField(
            value = searchText,
            onValueChange = { newText ->
                searchText = newText
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = {
                Text(text = "Suche")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Suche"
                )
            }
        )

        // zeigt Kategorien oder Ergebnisse
        if (searchText.isBlank()) {
            SearchCategoryGrid(categories = searchCategories)
        } else {
            SearchResultGrid(songs = filteredSongs)
        }
    }
}


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// Kategorien für Suche
private val searchCategories = listOf(
    "Podcasts",
    "Charts",
    "Neuheiten",
    "Genres",
    "Playlists",
    "Radios"
)


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// baut Kategorie Grid
@Composable
fun SearchCategoryGrid(categories: List<String>) {
    // zeigt Kategorien in zwei Spalten
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(categories) { category ->
            SearchCategoryItem(category = category)
        }
    }
}


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// baut Kategorie Kachel
@Composable
fun SearchCategoryItem(category: String) {
    // zeigt grüne Suchkachel
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.primary
    ) {
        Row(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = category,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// baut Ergebnis Grid
@Composable
fun SearchResultGrid(songs: List<Song>) {
    // zeigt Suchergebnisse in zwei Spalten
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(songs) { song ->
            SearchSongItem(song = song)
        }
    }
}


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// baut Song Ergebnis
@Composable
fun SearchSongItem(song: Song) {
    // zeigt Song Cover und Text
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Image(
            painter = painterResource(id = song.imageResource),
            contentDescription = song.title,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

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
}


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// zeigt Vorschau vom Suchscreen
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SearchScreenPreview() {
    // zeigt Suche im hellen Modus
    MusicAppTheme {
        SearchScreen()
    }
}


// TODO: ┏━ TASK #4.1 | #623
// TODO: ┗━ Suchscreen erstellen

// zeigt dunkle Vorschau vom Suchscreen
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun SearchScreenDarkPreview() {
    // zeigt Suche im Nachtmodus
    MusicAppTheme(darkTheme = true) {
        SearchScreen()
    }
}
