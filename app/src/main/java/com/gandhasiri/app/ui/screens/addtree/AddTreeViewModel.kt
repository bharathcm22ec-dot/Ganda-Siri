package com.gandhasiri.app.ui.screens.addtree

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gandhasiri.app.data.model.GrowthRecord
import com.gandhasiri.app.data.model.SandalwoodTree
import com.gandhasiri.app.data.repository.TreeRepository
import com.gandhasiri.app.util.calculateDerivedHealthScore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddTreeUiState(
    val treeCode: String = "",
    val sector: String = "",
    val plantedYear: String = "",
    val girthCm: String = "",
    val soilType: String = "",
    val soilPh: String = "",
    val latitude: String = "",
    val longitude: String = "",
    val altitude: String = "",
    val imageUri: String? = null,
    val errors: Map<String, String> = emptyMap()
)

@HiltViewModel
class AddTreeViewModel @Inject constructor(
    private val repository: TreeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddTreeUiState())
    val uiState: StateFlow<AddTreeUiState> = _uiState.asStateFlow()

    fun onTreeCodeChange(value: String) = _uiState.update { it.copy(treeCode = value) }
    fun onSectorChange(value: String) = _uiState.update { it.copy(sector = value) }
    fun onPlantedYearChange(value: String) = _uiState.update { it.copy(plantedYear = value) }
    fun onGirthChange(value: String) = _uiState.update { it.copy(girthCm = value) }
    fun onSoilTypeChange(value: String) = _uiState.update { it.copy(soilType = value) }
    fun onSoilPhChange(value: String) = _uiState.update { it.copy(soilPh = value) }
    fun onLatitudeChange(value: String) = _uiState.update { it.copy(latitude = value) }
    fun onLongitudeChange(value: String) = _uiState.update { it.copy(longitude = value) }
    fun onAltitudeChange(value: String) = _uiState.update { it.copy(altitude = value) }
    fun onImageUriChange(value: String?) = _uiState.update { it.copy(imageUri = value) }

    fun validateAndSave(onComplete: () -> Unit) {
        val state = _uiState.value
        val errors = mutableMapOf<String, String>()

        if (state.treeCode.isBlank()) errors["treeCode"] = "Tree code is required"
        
        val year = state.plantedYear.toIntOrNull()
        if (year == null) errors["plantedYear"] = "Invalid year"
        else if (year < 1980 || year > 2024) errors["plantedYear"] = "Year must be 1980-2024"

        val girth = state.girthCm.toFloatOrNull()
        if (girth == null || girth <= 0) errors["girthCm"] = "Girth must be positive"

        val ph = state.soilPh.toFloatOrNull()
        if (ph != null && (ph < 0 || ph > 14)) errors["soilPh"] = "pH must be 0-14"

        val lat = state.latitude.toDoubleOrNull()
        if (lat == null || lat < -90 || lat > 90) errors["latitude"] = "Invalid latitude"

        val lng = state.longitude.toDoubleOrNull()
        if (lng == null || lng < -180 || lng > 180) errors["longitude"] = "Invalid longitude"

        if (errors.isNotEmpty()) {
            _uiState.update { it.copy(errors = errors) }
            return
        }

        _uiState.update { it.copy(errors = emptyMap()) }

        val initialTree = SandalwoodTree(
            treeCode = if (state.treeCode.startsWith("GS-")) state.treeCode else "GS-${state.treeCode}",
            sector = state.sector.ifEmpty { "Main Estate" },
            plantedYear = year!!,
            healthScore = 100, // Placeholder
            harvestYearsRemaining = 15,
            heartwoodPercentage = 0,
            girthCm = girth!!,
            girthYoyCm = 0f,
            soilType = state.soilType.ifEmpty { "Loamy" },
            soilPh = ph ?: 7.0f,
            nitrogenLevel = "High",
            phosphorusLevel = "Medium",
            latitude = lat!!,
            longitude = lng!!,
            altitudeM = state.altitude.toIntOrNull() ?: 900,
            securityStatus = "Secure",
            hasFence = true,
            hasCctv = false,
            imageUri = state.imageUri
        )

        val newTree = initialTree.copy(
            healthScore = initialTree.calculateDerivedHealthScore(),
            heartwoodPercentage = (initialTree.plantedYear.let { 2024 - it } * 1.5).toInt().coerceIn(0, 100)
        )

        saveTree(newTree, onComplete)
    }

    private fun saveTree(tree: SandalwoodTree, onComplete: () -> Unit) {
        viewModelScope.launch {
            try {
                // 1. Enrich with realistic randomized data
                val enrichedTree = tree.copy(
                    harvestYearsRemaining = (12..18).random(),
                    securityStatus = listOf("Secure", "Monitored", "High Priority").random(),
                    nitrogenLevel = listOf("Optimal", "High", "Medium").random(),
                    phosphorusLevel = listOf("High", "Optimal", "Medium").random(),
                    heartwoodPercentage = (tree.plantedYear.let { 2024 - it } * 1.5).toInt().coerceIn(0, 100),
                    soilType = tree.soilType.ifEmpty { listOf("Loamy", "Red Soil", "Lateritic").random() }
                )

                val treeId = repository.insertTree(enrichedTree)

                // 2. Synthesize 3-5 years of growth history
                val historyCount = (3..5).random()
                val currentYear = 2024
                for (i in 1..historyCount) {
                    val year = currentYear - i
                    // Subtract roughly 2.5cm to 4.5cm of girth per year back in time
                    val historicalGirth = enrichedTree.girthCm - (i * (2.5f + (0..20).random() / 10f))
                    if (historicalGirth > 5f) {
                        repository.insertGrowthRecord(
                            GrowthRecord(
                                treeId = treeId,
                                year = year,
                                circumferenceCm = historicalGirth
                            )
                        )
                    }
                }

                onComplete()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
