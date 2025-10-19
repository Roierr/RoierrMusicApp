package com.example.musicapp.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.musicapp.data.model.Album
import com.example.musicapp.data.remote.MusicRepository
import com.example.musicapp.data.remote.RetrofitClient
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class MusicViewModel(private val repository: MusicRepository) : ViewModel() {

    private val _homeState = mutableStateOf<UiState<List<Album>>>(UiState.Loading)
    val homeState: State<UiState<List<Album>>> = _homeState

    private val _detailState = mutableStateOf<UiState<Album>>(UiState.Loading)
    val detailState: State<UiState<Album>> = _detailState

    private val _miniPlayerAlbum = mutableStateOf<Album?>(null)
    val miniPlayerAlbum: State<Album?> = _miniPlayerAlbum

    private val _isPlaying = mutableStateOf(false)
    val isPlaying: State<Boolean> = _isPlaying

    init {
        fetchAlbums()
    }

    private fun fetchAlbums() {
        viewModelScope.launch {
            _homeState.value = UiState.Loading
            try {
                val albums = repository.getAlbums()
                _homeState.value = UiState.Success(albums)
                _miniPlayerAlbum.value = albums.firstOrNull()
            } catch (e: Exception) {
                _homeState.value = UiState.Error("Failed to fetch albums")
            }
        }
    }

    fun fetchAlbumDetails(albumId: String) {
        viewModelScope.launch {
            _detailState.value = UiState.Loading
            try {
                val album = repository.getAlbumDetail(albumId)
                _detailState.value = UiState.Success(album)
                _miniPlayerAlbum.value = album
            } catch (e: Exception) {
                _detailState.value = UiState.Error("Failed to fetch album details")
            }
        }
    }

    fun onAlbumSelected(album: Album) {
        _miniPlayerAlbum.value = album
    }

    fun togglePlayPause() {
        _isPlaying.value = !_isPlaying.value
    }
}

class MusicViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MusicViewModel::class.java)) {
            val repository = MusicRepository(RetrofitClient.instance)
            @Suppress("UNCHECKED_CAST")
            return MusicViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}