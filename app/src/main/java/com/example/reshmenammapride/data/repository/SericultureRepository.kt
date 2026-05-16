package com.example.reshmenammapride.data.repository

import com.example.reshmenammapride.data.local.dao.BatchDao
import com.example.reshmenammapride.data.local.dao.ClimateEntryDao
import com.example.reshmenammapride.data.local.entity.BatchEntity
import com.example.reshmenammapride.data.local.entity.ClimateEntryEntity
import kotlinx.coroutines.flow.Flow

class SericultureRepository(
    private val batchDao: BatchDao,
    private val climateEntryDao: ClimateEntryDao
) {
    val allBatches: Flow<List<BatchEntity>> = batchDao.getAllBatches()
    val activeBatch: Flow<BatchEntity?> = batchDao.getActiveBatch()
    val latestClimateEntry: Flow<ClimateEntryEntity?> = climateEntryDao.getLatestEntry()

    fun getEntriesForBatch(batchId: Int): Flow<List<ClimateEntryEntity>> {
        return climateEntryDao.getEntriesForBatch(batchId)
    }

    suspend fun insertBatch(batch: BatchEntity) {
        batchDao.insertBatch(batch)
    }

    suspend fun updateBatch(batch: BatchEntity) {
        batchDao.updateBatch(batch)
    }

    suspend fun getBatchById(id: Int): BatchEntity? {
        return batchDao.getBatchById(id)
    }

    suspend fun insertClimateEntry(entry: ClimateEntryEntity) {
        climateEntryDao.insertClimateEntry(entry)
    }
}
