package com.example.reshmenammapride.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.reshmenammapride.data.local.entity.ClimateEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ClimateEntryDao {
    @Insert
    suspend fun insertClimateEntry(entry: ClimateEntryEntity)

    @Query("SELECT * FROM climate_entries WHERE batchId = :batchId ORDER BY timestamp DESC")
    fun getEntriesForBatch(batchId: Int): Flow<List<ClimateEntryEntity>>

    @Query("SELECT * FROM climate_entries ORDER BY timestamp DESC LIMIT 1")
    fun getLatestEntry(): Flow<ClimateEntryEntity?>
}
