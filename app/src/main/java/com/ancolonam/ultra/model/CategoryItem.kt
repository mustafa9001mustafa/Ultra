package com.ancolonam.ultra.model

data class CategoryItem(
    val title: String,
    val iconRes: Int,
    val hasAds: Boolean = false,
    val showArrow: Boolean = false
)