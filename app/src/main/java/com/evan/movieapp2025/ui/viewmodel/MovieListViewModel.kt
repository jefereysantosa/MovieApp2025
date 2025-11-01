package com.evan.movieapp2025.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.evan.movieapp2025.data.container.MovieServerContainer
import com.evan.movieapp2025.ui.model.DummyMovieData
import com.evan.movieapp2025.ui.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieListViewModel: ViewModel() {

    // Set
    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    // Get
    val movies: StateFlow<List<Movie>> = _movies

    init {
        loadMovie()
    }

    fun loadMovie(){
//        _movies.value = DummyMovieData.movies.toList()
        viewModelScope.launch {
            _movies.value =
                MovieServerContainer().MovieServerRepository.GetAllMovies().toList()
        }
    }


    fun toggleIsLiked(movie: Movie){
//        val index = DummyMovieData.movies.indexOfFirst {
//            it.title == movie.title
//        }
//        if (index == -1) return
//
//        val updated = DummyMovieData.movies[index].copy(
//            isFavorite = !DummyMovieData.movies[index].isFavorite
//        )
//
//        DummyMovieData.movies[index] = updated
//        loadMovie()

        viewModelScope.launch {
            if(movie.isFavorite){
                MovieServerContainer().MovieServerRepository.UnlikeMovie(movie.id)
            } else {
                MovieServerContainer().MovieServerRepository.LikeMovie(movie.id)
            }
            loadMovie()
        }

    }

}