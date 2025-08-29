package com.example.myapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ItemViewModel : ViewModel() {
    private val _allItems = MutableLiveData<List<Item>>()
    val allItems: LiveData<List<Item>> get() = _allItems

    private val _favoriteItems = MutableLiveData<List<Item>>(emptyList())
    val favoriteItems: LiveData<List<Item>> get() = _favoriteItems

    init {
        // Dummy data for testing
        _allItems.value = listOf(
            Item(1, "GTA_V", "Dogshit game", R.drawable.pic1, "https://www.fortnite.com/"),
            Item(2, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2"),
            Item(3, "Game 2", "Another great game", R.drawable.sample2, "https://example.com/2")
        )
    }

    fun toggleFavorite(item: Item) {
        item.isFavorite = !item.isFavorite

        // Update full list (so icons refresh)
        _allItems.value = _allItems.value?.map {
            if (it.id == item.id) item else it
        }

        // Update favorites list
        _favoriteItems.value = _allItems.value?.filter { it.isFavorite }
    }
}
