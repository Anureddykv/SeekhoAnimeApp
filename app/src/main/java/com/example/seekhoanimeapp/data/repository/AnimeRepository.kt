package com.example.seekhoanimeapp.data.repository

import android.content.Context
import androidx.lifecycle.LiveData
import com.example.seekhoanimeapp.data.local.AnimeDao
import com.example.seekhoanimeapp.data.local.AnimeEntity
import com.example.seekhoanimeapp.data.model.AnimeDetail
import com.example.seekhoanimeapp.data.model.CharacterData
import com.example.seekhoanimeapp.data.remote.AnimeApi
import com.example.seekhoanimeapp.utils.NetworkUtils

class AnimeRepository(
    private val api: AnimeApi,
    private val dao: AnimeDao,
    private val context: Context
) {

    val animeList: LiveData<List<AnimeEntity>> = dao.getAllAnime()

    suspend fun fetchAnime() {
        if (NetworkUtils.isOnline(context)) {
            val response = api.getTopAnime()
            val anime = response.data.map {
                AnimeEntity(
                    id = it.mal_id,
                    title = it.title,
                    imageUrl = it.images.jpg.image_url,
                    rating = it.score,
                    episodes = it.episodes
                )
            }
            dao.insertAll(anime)
        }
    }

    suspend fun getAnimeDetail(id: Int): AnimeDetail {
        return api.getAnimeDetail(id).data
    }

    suspend fun getAnimeCharacters(id: Int): List<CharacterData> {
        return try {
            api.getAnimeCharacters(id).data
        } catch (e: Exception) {
            emptyList()
        }
    }
}
