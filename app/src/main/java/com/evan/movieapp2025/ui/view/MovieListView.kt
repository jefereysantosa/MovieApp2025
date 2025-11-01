package com.evan.movieapp2025.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.evan.movieapp2025.ui.model.DummyMovieData
import com.evan.movieapp2025.ui.route.AppView
import com.evan.movieapp2025.ui.viewmodel.MovieListViewModel

@Composable
fun MovieListView(
    viewModel: MovieListViewModel = viewModel(),
    navController: NavController = rememberNavController()
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            viewModel.loadMovie() // runs once per resume
        }
    }

    val movies by viewModel.movies.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.padding(8.dp)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(4.dp)
        ) {
            items(movies) { movie ->
                MovieCard(
                    movie = movie,
                    onToggleLike = {viewModel.toggleIsLiked(movie)},
                    onCardClick = {
                        navController.navigate(
                            "${AppView.MovieDetail.name}/${movie.id}"
                        )
                    }
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
private fun MovieListViewPreview() {
    MovieListView()
}