package com.evan.movieapp2025.data.container

import com.evan.movieapp2025.data.repository.MovieServerRepository
import com.evan.movieapp2025.data.service.MovieServerService
import com.google.gson.GsonBuilder
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MovieServerContainer {

    companion object{
        val BASE_IMG_URL = "http://27.112.77.56:8015/media/posters/"
        val BASE_URL = "http://27.112.77.56:8015/"
        val ACCESS_TOKEN = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJldmFudGFudUBnbWFpbC5jb20iLCJpYXQiOjE3NjE2NDE5OTAsImV4cCI6MTc2MTcyODM5MH0.R2qYAeVSioHsXc-IqpPazLctneQT0UASYLHN5lC0lV32xmm71mxIwKNUu71NW8U2ry7b5VvqNk2Bm1lFN-SfAA"
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(ACCESS_TOKEN))
        .build()

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
        .baseUrl(BASE_URL)
        .client(client)
        .build()

    private val retrofitService: MovieServerService by lazy {
        retrofit.create(MovieServerService::class.java)
    }

    val MovieServerRepository : MovieServerRepository by lazy {
        MovieServerRepository(retrofitService)
    }

}

class AuthInterceptor(private val bearerToken: String): Interceptor {
    override fun intercept(chain: Interceptor.Chain): okhttp3.Response {
        val originalRequest = chain.request()
        val request = originalRequest.newBuilder()
            .header("Authorization", "Bearer $bearerToken")
            .build()
        return chain.proceed(request)
    }
}