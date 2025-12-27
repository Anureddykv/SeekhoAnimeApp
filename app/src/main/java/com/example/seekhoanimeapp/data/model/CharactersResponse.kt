package com.example.seekhoanimeapp.data.model

data class CharactersResponse(
    val data: List<CharacterData>
)

data class CharacterData(
    val character: CharacterInfo,
    val role: String,
    val voice_actors: List<VoiceActorInfo>
)

data class CharacterInfo(
    val mal_id: Int,
    val url: String,
    val images: CharacterImages,
    val name: String
)

data class CharacterImages(
    val jpg: CharacterJpg
)

data class CharacterJpg(
    val image_url: String
)

data class VoiceActorInfo(
    val person: PersonInfo,
    val language: String
)

data class PersonInfo(
    val name: String
)
