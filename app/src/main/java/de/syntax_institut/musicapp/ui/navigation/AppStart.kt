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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

// Baut App Grundgerüst
import androidx.compose.material3.Scaffold

// Baut Bottom Navigation
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text

// Holt Bottom Navigation Icons
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search

// Speichert Icon Typ
import androidx.compose.ui.graphics.vector.ImageVector

// Setzt Abstand vom Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding

// Baut Navigation
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel

// Holt Startseite
import de.syntax_institut.musicapp.ui.components.BottomPlayBar
import de.syntax_institut.musicapp.ui.components.HomeScreen

// Holt ViewModel für Songs
import de.syntax_institut.musicapp.ui.MusicViewModel

// Holt ViewModel für Player
import de.syntax_institut.musicapp.ui.PlayViewModel

// Holt Profilseite
import de.syntax_institut.musicapp.ui.screens.ProfileScreen

// Holt Abspiel Screen
import de.syntax_institut.musicapp.ui.screens.PlayScreen

// Holt Suchscreen
import de.syntax_institut.musicapp.ui.screens.SearchScreen

// Macht Route serialisierbar
import kotlinx.serialization.Serializable


// TODO: ┏━ TASK #2.3 | #615
// TODO: ┗━ Navigation

// Route für Home Screen
@Serializable
object HomeRoute


// TODO: ┏━ TASK #4.2 | #624
// TODO: ┗━ Bottom Navigation UI

// Route für Suche
@Serializable
object SearchRoute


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


// TODO: ┏━ TASK #4.2 | #624
// TODO: ┗━ Bottom Navigation UI

// speichert Daten für Tabs unten
enum class TabItem(
    val title: String,
    val icon: ImageVector
) {
    // Home Tab
    HOME(
        title = "Home",
        icon = Icons.Filled.Home
    ),

    // Suche Tab
    SEARCH(
        title = "Suche",
        icon = Icons.Filled.Search
    )
}


// TODO: ┏━ TASK #2.3 | #615
// TODO: ┗━ Navigation

// startet App Navigation
@Composable
fun AppStart(viewModel: MusicViewModel) {
    // merkt Navigation zwischen Screens
    val navController = rememberNavController()

    // merkt aktuellen Screen für markierten Tab
    val backStackEntry by navController.currentBackStackEntryAsState()

    // liest aktuellen Navigationseintrag
    val currentDestination = backStackEntry?.destination

    // liest aktuellen Song für Mini Player
    val currentSong by viewModel.currentSong.collectAsState()

    // prüft ob Player offen ist
    val isPlayerOpen = currentDestination?.hasRoute<PlayerRoute>() == true

    // zeigt App mit Bottom Bar
    Scaffold(
        bottomBar = {
            // blendet Bottom Bar im großen Player aus
            if (!isPlayerOpen) {
                // stapelt Mini Player direkt über Navigation
                Column {
                    // zeigt Mini Player
                    BottomPlayBar(
                        song = currentSong,
                        onOpenPlayer = {
                            navController.navigate(
                                PlayerRoute(
                                    id = currentSong.id,
                                    title = currentSong.title,
                                    artist = currentSong.artist,
                                    album = currentSong.album,
                                    duration = currentSong.duration,
                                    genre = currentSong.genre,
                                    imageResource = currentSong.imageResource
                                )
                            )
                        }
                    )

                    // zeigt Navigation unten
                    BottomNavigationBar(
                        currentDestination = currentDestination,
                        onOpenTab = { tabItem ->
                            when (tabItem) {
                                TabItem.HOME -> navController.navigate(HomeRoute)
                                TabItem.SEARCH -> navController.navigate(SearchRoute)
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        // zeigt Screens über Navigation
        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier.padding(innerPadding)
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

            // zeigt Suche Bildschirm
            composable<SearchRoute> {
                SearchScreen()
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

                PlayScreen(
                    song = playViewModel.song,
                    onDismiss = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}


// TODO: ┏━ TASK #4.2 | #624
// TODO: ┗━ Bottom Navigation UI

// baut Bottom Navigation Leiste
@Composable
fun BottomNavigationBar(
    currentDestination: NavDestination?,
    onOpenTab: (TabItem) -> Unit
) {
    // zeigt alle Tabs
    NavigationBar {
        TabItem.entries.forEach { tabItem ->
            // prüft ob Tab aktiv ist
            val selected = when (tabItem) {
                TabItem.HOME -> currentDestination?.hasRoute<HomeRoute>() == true
                TabItem.SEARCH -> currentDestination?.hasRoute<SearchRoute>() == true
            }

            // zeigt einzelnen Tab Button
            NavigationBarItem(
                selected = selected,
                onClick = {
                    onOpenTab(tabItem)
                },
                icon = {
                    Icon(
                        imageVector = tabItem.icon,
                        contentDescription = tabItem.title
                    )
                },
                label = {
                    Text(text = tabItem.title)
                }
            )
        }
    }
}
