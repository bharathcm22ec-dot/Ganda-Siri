package com.gandhasiri.app.data.local.dao

import androidx.room.*
import com.gandhasiri.app.data.model.SandalwoodTree
import kotlinx.coroutines.flow.Flow

@Dao
interface TreeDao {
    @Query("SELECT * FROM trees ORDER BY treeCode ASC")
    fun getAllTrees(): Flow<List<SandalwoodTree>>

    @Query("SELECT * FROM trees WHERE id = :id")
    suspend fun getTreeById(id: Long): SandalwoodTree?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTree(tree: SandalwoodTree): Long

    @Update
    suspend fun updateTree(tree: SandalwoodTree)

    @Delete
    suspend fun deleteTree(tree: SandalwoodTree)

    @Query("SELECT COUNT(*) FROM trees")
    fun getTreeCount(): Flow<Int>
}
