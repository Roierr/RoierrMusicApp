package com.example.musicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.musicapp.ui.screens.DetailScreen
import com.example.musicapp.ui.screens.HomeScreen
import com.example.musicapp.ui.theme.MusicAppTheme
import com.example.musicapp.viewmodel.MusicViewModel
import com.example.musicapp.viewmodel.MusicViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MusicApp()
                }
            }
        }
    }
}

@Composable
fun MusicApp() {
    val navController = rememberNavController()
    val musicViewModel: MusicViewModel = viewModel(factory = MusicViewModelFactory())

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                musicViewModel = musicViewModel,
                onAlbumClick = { albumId ->
                    navController.navigate("detail/$albumId")
                }
            )
        }
        composable(
            route = "detail/{albumId}",
            arguments = listOf(navArgument("albumId") { type = NavType.StringType })
        ) { backStackEntry ->
            val albumId = backStackEntry.arguments?.getString("albumId")
            requireNotNull(albumId) { "Album ID is required" }
            DetailScreen(
                albumId = albumId,
                musicViewModel = musicViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}