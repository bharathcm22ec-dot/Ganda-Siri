package com.gandhasiri.app.data.local.dao

import androidx.room.*
import com.gandhasiri.app.data.model.GrowthRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface GrowthDao {
    @Query("SELECT * FROM growth_records WHERE treeId = :treeId ORDER BY year DESC")
    fun getRecordsForTree(treeId: Long): Flow<List<GrowthRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: GrowthRecord)

    @Delete
    suspend fun deleteRecord(record: GrowthRecord)
}
