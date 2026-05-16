package com.example.reshmenammapride.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.reshmenammapride.data.local.entity.BatchEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BatchDao {
    @Insert
    suspend fun insertBatch(batch: BatchEntity)

    @Update
    suspend fun updateBatch(batch: BatchEntity)

    @Query("SELECT * FROM batches ORDER BY startDate DESC")
    fun getAllBatches(): Flow<List<BatchEntity>>

    @Query("SELECT * FROM batches WHERE isCompleted = 0 ORDER BY startDate DESC LIMIT 1")
    fun getActiveBatch(): Flow<BatchEntity?>

    @Query("SELECT * FROM batches WHERE id = :id")
    suspend fun getBatchById(id: Int): BatchEntity?
}
