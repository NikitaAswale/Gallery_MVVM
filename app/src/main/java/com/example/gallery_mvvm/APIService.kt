package com.example.gallery_mvvm

import retrofit2.http.GET

interface APIService {

    @GET("photos")
    suspend fun getPhotos(): List<Photos>
}