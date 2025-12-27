package com.example.seekhoanimeapp.data.remote

import com.example.seekhoanimeapp.data.model.AnimeDetailResponse
import com.example.seekhoanimeapp.data.model.CharactersResponse
import com.example.seekhoanimeapp.data.model.TopAnimeResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface AnimeApi {

    @GET("top/anime")
    suspend fun getTopAnime(): TopAnimeResponse

    @GET("anime/{id}")
    suspend fun getAnimeDetail(
        @Path("id") id: Int
    ): AnimeDetailResponse

    @GET("anime/{id}/characters")
    suspend fun getAnimeCharacters(
        @Path("id") id: Int
    ): CharactersResponse
}
