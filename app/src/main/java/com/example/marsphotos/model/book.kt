package com.example.marsphotos.model

import com.google.gson.annotations.SerializedName

data class BookListResponse(
    val items: List<BookItemDto> = emptyList()
)

data class BookItemDto(
    val id: String = "",
    val volumeInfo: VolumeInfoDto? = null
)

data class VolumeInfoDto(
    val title: String = "Sin titulo",
    val authors: List<String>? = null,
    val imageLinks: ImageLinksDto? = null
)

data class ImageLinksDto(
    val thumbnail: String? = null,
    @SerializedName("smallThumbnail")
    val smallThumbnail: String? = null
)