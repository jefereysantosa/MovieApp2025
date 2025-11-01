package com.evan.movieapp2025.ui.model

data class Movie(
    val title: String,
    val description: String,
    val rating: Double,
    val genre: String,
    val director: String,
    val releaseYear: Int,
    val posterResId: Int = 0,
    val posterPath: String = "",
    val isFavorite: Boolean = false,
    val id: Int = -1
)
