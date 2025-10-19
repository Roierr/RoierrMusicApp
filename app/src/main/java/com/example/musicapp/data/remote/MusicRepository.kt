package com.example.musicapp.data.remote

import com.example.musicapp.data.model.Album
import com.example.musicapp.data.model.Track

class MusicRepository(private val apiService: MusicApiService) {

    suspend fun getAlbums(): List<Album> {
        return apiService.getAlbums()
    }

    suspend fun getAlbumDetail(albumId: String): Album {
        val album = apiService.getAlbumDetail(albumId)
        val mockTracks = (1..10).map {
            Track(
                id = it.toString(),
                title = "${album.title} • Track $it",
                artist = album.artist
            )
        }
        return album.copy(tracks = mockTracks)
    }
}