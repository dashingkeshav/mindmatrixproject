package com.example.reshmenammapride.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "batches")
data class BatchEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val batchName: String,
    val breedType: String,
    val startDate: Long,
    val harvestDate: Long,
    val traysCount: Int,
    val instarStage: Int,
    val isCompleted: Boolean = false
)
