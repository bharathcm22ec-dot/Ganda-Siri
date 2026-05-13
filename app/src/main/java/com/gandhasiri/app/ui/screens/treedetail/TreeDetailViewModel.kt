package com.gandhasiri.app.ui.screens.treedetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gandhasiri.app.data.model.GrowthRecord
import com.gandhasiri.app.data.model.SandalwoodTree
import com.gandhasiri.app.data.repository.TreeRepository
import com.gandhasiri.app.util.calculateDerivedHealthScore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TreeDetailViewModel @Inject constructor(
    private val repository: TreeRepository
) : ViewModel() {

    private val _tree = MutableStateFlow<SandalwoodTree?>(null)
    val tree: StateFlow<SandalwoodTree?> = _tree.asStateFlow()

    private val _growthRecords = MutableStateFlow<List<GrowthRecord>>(emptyList())
    val growthRecords: StateFlow<List<GrowthRecord>> = _growthRecords.asStateFlow()

    fun loadTree(id: Long) {
        viewModelScope.launch {
            try {
                _tree.value = repository.getTreeById(id)
                repository.getGrowthRecords(id).collect { records ->
                    _growthRecords.value = records
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addGrowthRecord(record: GrowthRecord) {
        viewModelScope.launch {
            try {
                // 1. Insert the record
                repository.insertGrowthRecord(record)
                
                // 2. Update tree metrics (Girth, YoY, Heartwood, Health)
                _tree.value?.let { currentTree ->
                    val prevGirth = currentTree.girthCm
                    val yoyChange = if (prevGirth > 0) record.circumferenceCm - prevGirth else 0f
                    
                    val age = 2024 - currentTree.plantedYear
                    val ageFactor = (age - 8).coerceAtLeast(0)
                    val newHeartwood = ((ageFactor * 2.2) + (record.circumferenceCm / 3.5)).toInt().coerceIn(0, 100)

                    val updatedTree = currentTree.copy(
                        girthCm = record.circumferenceCm,
                        girthYoyCm = yoyChange,
                        heartwoodPercentage = newHeartwood
                    )
                    
                    // Recalculate health score using the updated tree data
                    val newHealth = updatedTree.calculateDerivedHealthScore()
                    
                    repository.updateTree(updatedTree.copy(healthScore = newHealth))
                }

                // 3. Reload data to reflect changes
                loadTree(record.treeId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun deleteTree(tree: SandalwoodTree, onComplete: () -> Unit) {
        viewModelScope.launch {
            try {
                repository.deleteTree(tree)
                onComplete()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
