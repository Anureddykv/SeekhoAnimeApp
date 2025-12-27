package com.example.seekhoanimeapp.ui.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.seekhoanimeapp.data.local.AnimeDatabase
import com.example.seekhoanimeapp.data.model.AnimeDetail
import com.example.seekhoanimeapp.data.model.CharacterData
import com.example.seekhoanimeapp.data.remote.ApiClient
import com.example.seekhoanimeapp.data.repository.AnimeRepository
import kotlinx.coroutines.launch

class AnimeDetailViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AnimeRepository

    private val _animeDetail = MutableLiveData<AnimeDetail>()
    val animeDetail: LiveData<AnimeDetail> = _animeDetail

    private val _animeCharacters = MutableLiveData<List<CharacterData>>()
    val animeCharacters: LiveData<List<CharacterData>> = _animeCharacters

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        val db = AnimeDatabase.getDatabase(application)
        repository = AnimeRepository(ApiClient.api, db.animeDao(), application)
    }

    fun loadAnime(id: Int) {
        if (_animeDetail.value != null) return

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val detail = repository.getAnimeDetail(id)
                _animeDetail.value = detail

                val characters = repository.getAnimeCharacters(id)
                    .filter { it.role.equals("Main", ignoreCase = true) }
                _animeCharacters.value = characters
            } catch (e: Exception) {
                _error.value = "Failed to load details: ${e.localizedMessage}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
