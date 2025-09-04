package com.example.myapplication

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("posts/1")
    suspend fun getPost(): Post

    @POST("api/books")
    suspend fun createBook(@Body book: Book): Book }