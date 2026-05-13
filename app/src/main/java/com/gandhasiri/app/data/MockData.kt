package com.gandhasiri.app.data

import com.gandhasiri.app.data.model.GrowthRecord
import com.gandhasiri.app.data.model.SandalwoodTree

/**
 * Provides mock/hardcoded data for Phase 1 frontend development.
 * This will be replaced by Room DAO queries in Phase 2.
 */
object MockData {

    val trees = listOf(
        SandalwoodTree(
            id = 1,
            treeCode = "GS-001",
            sector = "Sector 4, West Ridge Estate",
            plantedYear = 2018,
            healthScore = 92,
            harvestYearsRemaining = 7,
            heartwoodPercentage = 65,
            girthCm = 42f,
            girthYoyCm = 8f,
            soilType = "Loamy Sand",
            soilPh = 6.8f,
            nitrogenLevel = "High",
            phosphorusLevel = "Medium",
            latitude = 12.97,
            longitude = 77.59,
            altitudeM = 920,
            securityStatus = "Secure",
            hasFence = true,
            hasCctv = true
        ),
        SandalwoodTree(
            id = 2,
            treeCode = "GS-042",
            sector = "Sector 2, East Valley",
            plantedYear = 2019,
            healthScore = 85,
            harvestYearsRemaining = 9,
            heartwoodPercentage = 48,
            girthCm = 35f,
            girthYoyCm = 6f,
            soilType = "Red Loam",
            soilPh = 6.5f,
            nitrogenLevel = "Medium",
            phosphorusLevel = "High",
            latitude = 12.95,
            longitude = 77.61,
            altitudeM = 885,
            securityStatus = "Secure",
            hasFence = true,
            hasCctv = false
        ),
        SandalwoodTree(
            id = 3,
            treeCode = "GS-089",
            sector = "Sector 1, North Hill",
            plantedYear = 2020,
            healthScore = 78,
            harvestYearsRemaining = 11,
            heartwoodPercentage = 32,
            girthCm = 28f,
            girthYoyCm = 5f,
            soilType = "Sandy Clay",
            soilPh = 7.0f,
            nitrogenLevel = "Low",
            phosphorusLevel = "Medium",
            latitude = 12.99,
            longitude = 77.57,
            altitudeM = 950,
            securityStatus = "Secure",
            hasFence = true,
            hasCctv = true
        ),
        SandalwoodTree(
            id = 4,
            treeCode = "GS-105",
            sector = "Sector 3, South Plateau",
            plantedYear = 2017,
            healthScore = 95,
            harvestYearsRemaining = 5,
            heartwoodPercentage = 72,
            girthCm = 48f,
            girthYoyCm = 7f,
            soilType = "Loamy Sand",
            soilPh = 6.6f,
            nitrogenLevel = "High",
            phosphorusLevel = "High",
            latitude = 12.93,
            longitude = 77.60,
            altitudeM = 900,
            securityStatus = "Secure",
            hasFence = true,
            hasCctv = true
        ),
        SandalwoodTree(
            id = 5,
            treeCode = "GS-127",
            sector = "Sector 5, Central Grove",
            plantedYear = 2021,
            healthScore = 88,
            harvestYearsRemaining = 12,
            heartwoodPercentage = 25,
            girthCm = 22f,
            girthYoyCm = 4f,
            soilType = "Red Loam",
            soilPh = 6.9f,
            nitrogenLevel = "Medium",
            phosphorusLevel = "Medium",
            latitude = 12.96,
            longitude = 77.58,
            altitudeM = 910,
            securityStatus = "Warning",
            hasFence = false,
            hasCctv = true
        )
    )

    fun getGrowthRecords(treeId: Long): List<GrowthRecord> = when (treeId) {
        1L -> listOf(
            GrowthRecord(1, 1, 2019, 18f),
            GrowthRecord(2, 1, 2020, 24f),
            GrowthRecord(3, 1, 2021, 30f),
            GrowthRecord(4, 1, 2022, 36f),
            GrowthRecord(5, 1, 2023, 42f),
        )
        2L -> listOf(
            GrowthRecord(6, 2, 2020, 12f),
            GrowthRecord(7, 2, 2021, 19f),
            GrowthRecord(8, 2, 2022, 27f),
            GrowthRecord(9, 2, 2023, 35f),
        )
        3L -> listOf(
            GrowthRecord(10, 3, 2021, 10f),
            GrowthRecord(11, 3, 2022, 18f),
            GrowthRecord(12, 3, 2023, 28f),
        )
        else -> listOf(
            GrowthRecord(0, treeId, 2019, 15f),
            GrowthRecord(0, treeId, 2020, 22f),
            GrowthRecord(0, treeId, 2021, 30f),
            GrowthRecord(0, treeId, 2022, 38f),
            GrowthRecord(0, treeId, 2023, 45f),
        )
    }

    // Estate-level summary stats for dashboard
    val estateHealthPercent = 98
    val totalTrees = trees.size
    val moisturePercent = 42
}
