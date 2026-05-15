package com.mindmatrix.kashtakala.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "portfolio_items")
data class PortfolioItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val projectName: String,
    val clientName: String,
    val description: String,
    val projectCost: Double,
    val completionDate: String,
    val photoUri: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
