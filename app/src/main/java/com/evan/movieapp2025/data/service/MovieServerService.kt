package com.evan.movieapp2025.data.service

import com.evan.movieapp2025.data.dto.RequestLogin
import com.evan.movieapp2025.data.dto.RequestRegister
import com.evan.movieapp2025.data.dto.ResponseMovies
import com.evan.movieapp2025.data.dto.ResponseMoviesItem
import com.evan.movieapp2025.data.dto.ResponseStatusLike
import com.evan.movieapp2025.data.dto.ResponseToken
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE

import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface MovieServerService {

    @GET("api/movies")
    suspend fun GetMovies(): Response<ResponseMovies>

    @GET("api/movies/{id}")
    suspend fun GetMovieById(@Path("id") id: Int):
            Response<ResponseMoviesItem>

    @GET("api/movies/{id}/like")
    suspend fun CheckLike(@Path("id") id: Int): Response<ResponseStatusLike>

    @POST("api/movies/{id}/like")
    suspend fun Like(@Path("id") id: Int): Response<Unit>

    @DELETE("api/movies/{id}/like")
    suspend fun Unlike(@Path("id") id: Int): Response<Unit>

    @POST("api/auth/register")
    suspend fun Register(@Body register: RequestRegister): Response<ResponseToken>

    @POST("api/auth/login")
    suspend fun Login(@Body login: RequestLogin): Response<ResponseToken>

}