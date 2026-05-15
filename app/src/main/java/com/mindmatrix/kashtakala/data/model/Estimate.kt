package com.mindmatrix.kashtakala.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "estimates")
data class Estimate(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val furnitureType: String,
    val woodType: String,
    val lengthFt: Double,
    val widthFt: Double,
    val heightFt: Double,
    val woodCft: Double,
    val materialCost: Double,
    val laborCost: Double,
    val totalCost: Double,
    val laborDays: Int,
    val laborRate: Int,
    val createdAt: Long = System.currentTimeMillis()
)
