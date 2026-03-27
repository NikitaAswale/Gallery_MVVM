package com.example.gallery_mvvm

class Repository {
    private val apiService = RetrofitInstance.api

    suspend fun getPhotos(): List<Photos> {
        return try {
            apiService.getPhotos()
        } catch (e: Exception) {
            emptyList()
        }
    }
}