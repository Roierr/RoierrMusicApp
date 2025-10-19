package com.example.musicapp.data.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Album(
    @SerializedName("_id", alternate = ["id"])
    val id: String,
    val title: String,
    val artist: String,
    val description: String,
    @SerializedName("image")
    val imageUrl: String,
    val tracks: List<Track> = emptyList()
) : Serializable

data class Track(
    val id: String,
    val title: String,
    val artist: String
) : Serializable