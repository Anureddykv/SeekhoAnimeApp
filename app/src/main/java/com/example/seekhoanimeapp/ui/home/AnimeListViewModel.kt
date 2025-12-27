package com.example.seekhoanimeapp.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.seekhoanimeapp.data.local.AnimeDatabase
import com.example.seekhoanimeapp.data.local.AnimeEntity
import com.example.seekhoanimeapp.data.remote.ApiClient
import com.example.seekhoanimeapp.data.repository.AnimeRepository
import com.example.seekhoanimeapp.utils.NetworkUtils
import kotlinx.coroutines.launch

class AnimeListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AnimeRepository
    val animeList: LiveData<List<AnimeEntity>>

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        val db = AnimeDatabase.getDatabase(application)
        repository = AnimeRepository(ApiClient.api, db.animeDao(), application)
        animeList = repository.animeList
        refreshAnime()
    }

    fun refreshAnime() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                if (NetworkUtils.isOnline(getApplication())) {
                    repository.fetchAnime()
                } else if (animeList.value.isNullOrEmpty()) {
                    _error.value = "No internet connection and no cached data."
                }
            } catch (e: Exception) {
                _error.value = "Failed to fetch anime: ${e.localizedMessage}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
