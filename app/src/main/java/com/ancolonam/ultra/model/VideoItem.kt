package com.ancolonam.ultra.model

data class VideoItem(
    val title: String,
    val thumbnailRes: Int,
    val hasAds: Boolean = false
)