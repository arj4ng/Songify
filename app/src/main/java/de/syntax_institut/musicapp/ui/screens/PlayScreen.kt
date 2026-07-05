package de.syntax_institut.musicapp.ui.screens

// app/src/main/java/de/syntax_institut/musicapp/ui/screens/PlayScreen.kt
// PlayScreen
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
// TODO: ║   PlayScreen.kt     ║
// TODO: ╚═════════════════════╝

// Holt Nachtmodus für Preview
import android.content.res.Configuration

// Baut Bild und Layout
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

// Baut Größen und Abstände
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size

// Macht Cover Ecken rund
import androidx.compose.foundation.shape.RoundedCornerShape

// Holt Player Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious

// Baut Player Elemente
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text

// Gibt Composable frei
import androidx.compose.runtime.Composable

// Speichert Slider Zustand
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

// Schneidet Cover zu
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

// Setzt Ausrichtung
import androidx.compose.ui.Alignment

// Setzt Bild Zuschnitt
import androidx.compose.ui.layout.ContentScale

// Holt Bild aus Drawable
import androidx.compose.ui.res.painterResource

// Zeigt Preview in Android Studio
import androidx.compose.ui.tooling.preview.Preview

// Setzt Schrift
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Holt Beispiel Song
import de.syntax_institut.musicapp.data.DataSource

// Holt Song Modell
import de.syntax_institut.musicapp.data.Song

// Holt App Theme
import de.syntax_institut.musicapp.ui.theme.MusicAppTheme


// TODO: ┏━ TASK #3.2 | #619
// TODO: ┗━ Play Screen

// baut Abspiel Screen
@Composable
fun PlayScreen(
    song: Song,
    onDismiss: () -> Unit = {}
) {
    // merkt aktuellen Fortschritt
    var progress by remember { mutableFloatStateOf(0.4f) }

    // legt Button über Player Inhalt
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 28.dp, vertical = 42.dp)
    ) {
        // zeigt Zurück Button
        IconButton(
            onClick = onDismiss,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = (-8).dp, y = (-12).dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Schließen",
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(34.dp)
            )
        }

        // zeigt Player Inhalt
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // zeigt Song Cover
            Image(
                painter = painterResource(id = song.imageResource),
                contentDescription = song.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(26.dp)),
                contentScale = ContentScale.Crop
            )

            // zeigt Titel und Künstler
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = song.title,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "${song.artist} · ${song.album}",
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // zeigt Fortschritt und Zeiten
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Slider(
                    value = progress,
                    onValueChange = { newProgress ->
                        progress = newProgress
                    }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "0:00",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Text(
                        text = song.duration,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // zeigt Player Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Filled.SkipPrevious,
                        contentDescription = "Vorheriger Song",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(42.dp)
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Abspielen",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(72.dp)
                    )
                }

                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Filled.SkipNext,
                        contentDescription = "Nächster Song",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }
        }
    }
}


// TODO: ┏━ TASK #3.2 | #619
// TODO: ┗━ Play Screen

// zeigt Vorschau vom Player
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PlayScreenPreview() {
    // zeigt Player mit Beispiel Song
    MusicAppTheme {
        PlayScreen(song = DataSource.songs[2])
    }
}


// TODO: ┏━ TASK #3.2 | #619
// TODO: ┗━ Play Screen

// zeigt dunkle Vorschau vom Player
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun PlayScreenDarkPreview() {
    // zeigt Player im Nachtmodus
    MusicAppTheme(darkTheme = true) {
        PlayScreen(song = DataSource.songs[2])
    }
}
