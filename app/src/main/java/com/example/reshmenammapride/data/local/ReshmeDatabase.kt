package com.example.reshmenammapride.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.reshmenammapride.data.local.dao.BatchDao
import com.example.reshmenammapride.data.local.dao.ClimateEntryDao
import com.example.reshmenammapride.data.local.entity.BatchEntity
import com.example.reshmenammapride.data.local.entity.ClimateEntryEntity

@Database(entities = [BatchEntity::class, ClimateEntryEntity::class], version = 1, exportSchema = false)
abstract class ReshmeDatabase : RoomDatabase() {
    abstract fun batchDao(): BatchDao
    abstract fun climateEntryDao(): ClimateEntryDao

    companion object {
        @Volatile
        private var INSTANCE: ReshmeDatabase? = null

        fun getDatabase(context: Context): ReshmeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ReshmeDatabase::class.java,
                    "reshme_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
