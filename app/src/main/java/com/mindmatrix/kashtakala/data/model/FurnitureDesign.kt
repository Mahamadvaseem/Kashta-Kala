package com.mindmatrix.kashtakala.data.model

data class FurnitureDesign(
    val id: Int,
    val name: String,
    val category: String,
    val style: String,
    val description: String,
    val priceRange: String,
    val buildTimeDays: Int,
    val recommendedWood: String,
    val dimensions: String,
    val difficulty: String,
    val bgColorHex: String = "#8B4513",
    val imageUrl: String,
)
