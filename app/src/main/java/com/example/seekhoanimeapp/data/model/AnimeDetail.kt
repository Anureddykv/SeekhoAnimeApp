package com.example.seekhoanimeapp.data.model

data class AnimeDetail(
    val mal_id: Int,
    val title: String,
    val synopsis: String?,
    val episodes: Int?,
    val score: Double?,
    val images: Images,
    val trailer: Trailer?,
    val genres: List<Genre>
)

data class Trailer(
    val youtube_id: String?,
    val url: String?,
    val embed_url: String?
)

data class Genre(
    val name: String
)
