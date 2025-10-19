package com.example.musicapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.musicapp.data.model.Album
import com.example.musicapp.ui.components.*
import com.example.musicapp.viewmodel.MusicViewModel
import com.example.musicapp.viewmodel.MusicViewModelFactory
import com.example.musicapp.viewmodel.UiState

@Composable
fun HomeScreen(
    musicViewModel: MusicViewModel,
    onAlbumClick: (String) -> Unit
) {
    val uiState by musicViewModel.homeState
    val miniPlayerAlbum by musicViewModel.miniPlayerAlbum
    val isPlaying by musicViewModel.isPlaying

    Scaffold(
        bottomBar = {
            miniPlayerAlbum?.let { album ->
                MiniPlayer(
                    album = album,
                    isPlaying = isPlaying,
                    onTogglePlayPause = { musicViewModel.togglePlayPause() }
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFF3E5F5), // Un morado muy, muy claro
                            Color.White
                        )
                    )
                )
                .padding(paddingValues)
        ) {
            when (val state = uiState) {
                is UiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is UiState.Success -> {
                    HomeContent(
                        albums = state.data,
                        onAlbumClick = { albumId ->
                            state.data.find { it.id == albumId }?.let {
                                musicViewModel.onAlbumSelected(it)
                            }
                            onAlbumClick(albumId)
                        }
                    )
                }
                is UiState.Error -> {
                    Text(
                        text = state.message,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}

@Composable
fun HomeContent(albums: List<Album>, onAlbumClick: (String) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            HomeHeader(userName = "Rogelio Ayala")
        }
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item {
            SectionHeader(title = "Albums")
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(albums) { album ->
                    AlbumCarouselCard(album = album, onAlbumClick = onAlbumClick)
                }
            }
        }
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item {
            SectionHeader(title = "Recently Played")
        }
        items(albums.reversed()) { album ->
            RecentlyPlayedCard(album = album, onAlbumClick = onAlbumClick)
        }
    }
}