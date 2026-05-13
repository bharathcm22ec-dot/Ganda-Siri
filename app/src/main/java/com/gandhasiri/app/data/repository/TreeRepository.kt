package com.gandhasiri.app.data.repository

import com.gandhasiri.app.data.local.dao.GrowthDao
import com.gandhasiri.app.data.local.dao.TreeDao
import com.gandhasiri.app.data.model.GrowthRecord
import com.gandhasiri.app.data.model.SandalwoodTree
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TreeRepository @Inject constructor(
    private val treeDao: TreeDao,
    private val growthDao: GrowthDao
) {
    fun getAllTrees(): Flow<List<SandalwoodTree>> = treeDao.getAllTrees()

    fun getTreeCount(): Flow<Int> = treeDao.getTreeCount()

    suspend fun getTreeById(id: Long): SandalwoodTree? = treeDao.getTreeById(id)

    fun getGrowthRecords(treeId: Long): Flow<List<GrowthRecord>> = growthDao.getRecordsForTree(treeId)

    suspend fun insertTree(tree: SandalwoodTree) = treeDao.insertTree(tree)

    suspend fun updateTree(tree: SandalwoodTree) = treeDao.updateTree(tree)

    suspend fun insertGrowthRecord(record: GrowthRecord) = growthDao.insertRecord(record)

    suspend fun deleteTree(tree: SandalwoodTree) = treeDao.deleteTree(tree)
}
