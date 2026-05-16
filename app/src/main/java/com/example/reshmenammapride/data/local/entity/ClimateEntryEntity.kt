package com.example.reshmenammapride.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "climate_entries")
data class ClimateEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val batchId: Int,
    val temperature: Float,
    val humidity: Float,
    val timestamp: Long,
    val advice: String,
    val safetyLevel: String // "Green", "Orange", "Red"
)
