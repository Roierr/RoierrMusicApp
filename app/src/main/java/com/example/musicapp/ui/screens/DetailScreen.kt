package com.example.musicapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.musicapp.data.model.Album
import com.example.musicapp.data.model.Track
import com.example.musicapp.ui.components.MiniPlayer
import com.example.musicapp.viewmodel.MusicViewModel
import com.example.musicapp.viewmodel.UiState


@Composable
fun DetailScreen(
    albumId: String,
    musicViewModel: MusicViewModel,
    onBack: () -> Unit
) {
    LaunchedEffect(key1 = albumId) {
        musicViewModel.fetchAlbumDetails(albumId)
    }

    val uiState by musicViewModel.detailState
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
                            Color(0xFFF3E5F5),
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
                    AlbumDetailContent(album = state.data, onBack = onBack)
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
fun AlbumDetailContent(album: Album, onBack: () -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            DetailHeader(album = album, onBack = onBack)
        }
        item {
            AlbumInfo(album = album)
        }
        items(album.tracks) { track ->
            TrackItem(track = track, imageUrl = album.imageUrl)
        }
    }
}

@Composable
fun DetailHeader(album: Album, onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(400.dp)
    ) {
        AsyncImage(
            model = album.imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(24.dp))
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color(0xFF4B0082).copy(alpha = 0.8f)),
                        startY = 400f
                    )
                )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            IconButton(onClick = { /*TODO*/ }) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = "Favorite", tint = Color.White)
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(24.dp)
        ) {
            Text(album.title, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
            Text(album.artist, color = Color.White.copy(alpha = 0.8f), fontSize = 18.sp)
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-32).dp, y = (-32).dp)
                .size(64.dp)
                .clip(CircleShape)
                .background(Color(0xFF8A2BE2))
                .clickable() {},
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play Album",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}
@Composable
fun AlbumInfo(album: Album) {
    Column(modifier = Modifier.padding(16.dp)) {

        Spacer(modifier = Modifier.height(24.dp))
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("About this album", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(album.description, color = Color.Gray, fontSize = 14.sp)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        AssistChip(
            onClick = {  },
            label = { Text("Artist: ${album.artist}") }
        )
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun TrackItem(track: Track, imageUrl: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(6.dp))
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(track.title, fontWeight = FontWeight.Medium)
            Text(track.artist, color = Color.Gray, fontSize = 12.sp)
        }
        Icon(Icons.Default.MoreVert, contentDescription = "Options", tint = Color.Gray)
    }
}