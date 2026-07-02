package de.syntax_institut.musicapp.ui.navigation

// app/src/main/java/de/syntax_institut/musicapp/ui/navigation/AppStart.kt
// AppStart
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

// TODO: ╔══ [ MusicApp ] ═══╗
// TODO: ║     AppStart.kt   ║
// TODO: ╚═══════════════════╝

// Gibt Composable frei
import androidx.compose.runtime.Composable

// Baut Navigation
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel

// Holt Startseite
import de.syntax_institut.musicapp.ui.components.HomeScreen

// Holt ViewModel für Songs
import de.syntax_institut.musicapp.ui.MusicViewModel

// Holt ViewModel für Player
import de.syntax_institut.musicapp.ui.PlayViewModel

// Holt Profilseite
import de.syntax_institut.musicapp.ui.screens.ProfileScreen

// Holt Abspiel Screen
import de.syntax_institut.musicapp.ui.screens.PlayScreen

// Macht Route serialisierbar
import kotlinx.serialization.Serializable


// TODO: ┏━ TASK #2.3 | #615
// TODO: ┗━ Navigation

// Route für Home Screen
@Serializable
object HomeRoute


// TODO: ┏━ TASK #2.3 | #615
// TODO: ┗━ Navigation

// Route für Profil Screen
@Serializable
object ProfileRoute


// TODO: ┏━ TASK #3.1 | #620
// TODO: ┗━ Navhost anpassen

// Route für Abspiel Screen mit Song Daten
@Serializable
data class PlayerRoute(
    val id: Int,
    val title: String,
    val artist: String,
    val album: String,
    val duration: String,
    val genre: String,
    val imageResource: Int
)


// TODO: ┏━ TASK #2.3 | #615
// TODO: ┗━ Navigation

// startet App Navigation
@Composable
fun AppStart(viewModel: MusicViewModel) {
    // merkt Navigation zwischen Screens
    val navController = rememberNavController()

    // zeigt Screens über Navigation
    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        // zeigt Home als Startbildschirm
        composable<HomeRoute> {
            HomeScreen(
                viewModel = viewModel,
                onOpenProfile = {
                    navController.navigate(ProfileRoute)
                },
                onOpenSong = { song ->
                    navController.navigate(
                        PlayerRoute(
                            id = song.id,
                            title = song.title,
                            artist = song.artist,
                            album = song.album,
                            duration = song.duration,
                            genre = song.genre,
                            imageResource = song.imageResource
                        )
                    )
                }
            )
        }

        // zeigt Profil Bildschirm
        composable<ProfileRoute> {
            ProfileScreen(
                onBackHome = {
                    navController.popBackStack()
                }
            )
        }

        // TODO: ┏━ TASK #3.1 | #620
        // TODO: ┗━ Navhost anpassen

        // zeigt Abspiel Screen mit Song Daten
        composable<PlayerRoute> {
            val playViewModel: PlayViewModel = viewModel()

            PlayScreen(song = playViewModel.song)
        }
    }
}
