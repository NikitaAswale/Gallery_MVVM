package com.example.gallery_mvvm


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val repository = Repository()

    private val _photos = MutableStateFlow<List<Photos>>(emptyList())
    val photos: StateFlow<List<Photos>> = _photos

    init {
        fetchPhotos()
    }

    fun fetchPhotos() {
        viewModelScope.launch {
            _photos.value = repository.getPhotos()
        }
    }
}
