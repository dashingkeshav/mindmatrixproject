package com.example.reshmenammapride.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reshmenammapride.data.local.entity.BatchEntity
import com.example.reshmenammapride.data.local.entity.ClimateEntryEntity
import com.example.reshmenammapride.data.repository.SericultureRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainViewModel(private val repository: SericultureRepository) : ViewModel() {

    private val _activeBatch = MutableStateFlow<BatchEntity?>(null)
    val activeBatch: StateFlow<BatchEntity?> = _activeBatch.asStateFlow()

    private val _allBatches = MutableStateFlow<List<BatchEntity>>(emptyList())
    val allBatches: StateFlow<List<BatchEntity>> = _allBatches.asStateFlow()

    private val _latestClimateEntry = MutableStateFlow<ClimateEntryEntity?>(null)
    val latestClimateEntry: StateFlow<ClimateEntryEntity?> = _latestClimateEntry.asStateFlow()

    private val _currentBatchEntries = MutableStateFlow<List<ClimateEntryEntity>>(emptyList())
    val currentBatchEntries: StateFlow<List<ClimateEntryEntity>> = _currentBatchEntries.asStateFlow()

    init {
        viewModelScope.launch {
            repository.activeBatch.collectLatest { batch ->
                _activeBatch.value = batch
                batch?.let { b ->
                    repository.getEntriesForBatch(b.id).collectLatest { entries ->
                        _currentBatchEntries.value = entries
                    }
                }
            }
        }

        viewModelScope.launch {
            repository.allBatches.collectLatest { batches ->
                _allBatches.value = batches
            }
        }

        viewModelScope.launch {
            repository.latestClimateEntry.collectLatest { entry ->
                _latestClimateEntry.value = entry
            }
        }
    }

    fun addBatch(batchName: String, breedType: String, startDate: Long, harvestDate: Long, traysCount: Int) {
        viewModelScope.launch {
            val newBatch = BatchEntity(
                batchName = batchName,
                breedType = breedType,
                startDate = startDate,
                harvestDate = harvestDate,
                traysCount = traysCount,
                instarStage = 1,
                isCompleted = false
            )
            repository.insertBatch(newBatch)
        }
    }

    fun addClimateEntry(batchId: Int, temp: Float, humidity: Float, advice: String, safetyLevel: String) {
        viewModelScope.launch {
            val newEntry = ClimateEntryEntity(
                batchId = batchId,
                temperature = temp,
                humidity = humidity,
                timestamp = System.currentTimeMillis(),
                advice = advice,
                safetyLevel = safetyLevel
            )
            repository.insertClimateEntry(newEntry)
        }
    }

    fun completeBatch(batch: BatchEntity) {
        viewModelScope.launch {
            val updatedBatch = batch.copy(isCompleted = true)
            repository.updateBatch(updatedBatch)
        }
    }
}
