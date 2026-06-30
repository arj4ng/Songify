package de.syntax_institut.musicapp.ui.screens

// Holt Nachtmodus für Preview
import android.content.res.Configuration

// app/src/main/java/de/syntax_institut/musicapp/ui/screens/ProfileScreen.kt
// ProfileScreen
//
// Created by Arjang Khademi on 30.06.2026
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

// TODO: ╔══ [ MusicApp ] ════════╗
// TODO: ║   ProfileScreen.kt     ║
// TODO: ╚════════════════════════╝

// Baut Bild und Text übereinander
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box

// Baut Spalten und Reihen
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

// Baut Größen und Abstände
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

// Macht Formen rund
import androidx.compose.foundation.shape.RoundedCornerShape

// Baut Button, Icon und Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

// Gibt Composable frei
import androidx.compose.runtime.Composable

// Schneidet Bild zu
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip

// Setzt Ausrichtung
import androidx.compose.ui.Alignment

// Setzt Bild Zuschnitt
import androidx.compose.ui.layout.ContentScale

// Setzt Farben
import androidx.compose.ui.graphics.Color

// Holt Bild aus Drawable
import androidx.compose.ui.res.painterResource

// Zeigt Preview in Android Studio
import androidx.compose.ui.tooling.preview.Preview

// Setzt Schrift
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Holt App Ressourcen
import de.syntax_institut.musicapp.R

// Holt App Theme
import de.syntax_institut.musicapp.ui.theme.MusicAppTheme


// TODO: ┏━ TASK #2.2 | #614
// TODO: ┗━ Home / Profil Screens

// baut Profilansicht
@Composable
fun ProfileScreen(onBackHome: () -> Unit) {
    // zeigt Profil Inhalt untereinander
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // zeigt großes Profilbild mit Name
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.user_pic),
                contentDescription = "Profilbild",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // TODO: ┏━ TASK #2.4 | #616
            // TODO: ┗━ Zurückbutton

            // navigiert zurück zur Startseite
            IconButton(
                onClick = onBackHome,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = 22.dp, start = 16.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Zurück",
                    tint = Color.White
                )
            }

            // zeigt Künstlernamen auf Bild
            Text(
                text = "DJ Syntax",
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(24.dp),
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        // zeigt Profil Zahlen
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 26.dp, start = 24.dp, end = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ProfileStat(number = "245", label = "Follower")
            ProfileStat(number = "180", label = "Folgt")
            ProfileStat(number = "52", label = "Playlists")
        }

        // zeigt Follow Button
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 28.dp)
        ) {
            Text(text = "Folgen")
        }

        // zeigt Genre Bereich
        Text(
            text = "Lieblingsgenres",
            modifier = Modifier.padding(top = 36.dp, start = 24.dp),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        // zeigt Genre Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp, start = 24.dp, end = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            GenreChip(text = "Rock")
            GenreChip(text = "Pop")
            GenreChip(text = "Hip-Hop")
        }

    }
}


// TODO: ┏━ TASK #2.2 | #614
// TODO: ┗━ Home / Profil Screens

// zeigt eine Profil Zahl
@Composable
fun ProfileStat(
    number: String,
    label: String
) {
    // zeigt Zahl und Beschriftung
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = number,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = label,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}


// TODO: ┏━ TASK #2.2 | #614
// TODO: ┗━ Home / Profil Screens

// zeigt Genre als Chip
@Composable
fun GenreChip(text: String) {
    // zeigt graue Kapsel mit Genre
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}


// TODO: ┏━ TASK #2.2 | #614
// TODO: ┗━ Home / Profil Screens

// zeigt Vorschau vom Profil
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    // zeigt Profil mit Theme
    MusicAppTheme {
        ProfileScreen(onBackHome = {})
    }
}


// TODO: ┏━ TASK #2.5 | #617
// TODO: ┗━ Theme einstellen

// zeigt dunkle Vorschau vom Profil
@Preview(
    showBackground = true,
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ProfileScreenDarkPreview() {
    // zeigt Profil im Nachtmodus
    MusicAppTheme(darkTheme = true) {
        ProfileScreen(onBackHome = {})
    }
}
