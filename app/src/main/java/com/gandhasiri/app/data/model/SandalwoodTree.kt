package com.gandhasiri.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing a sandalwood tree in the estate.
 * Maps to the tree detail screen and sapling health list.
 */
@Entity(tableName = "trees")
data class SandalwoodTree(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val treeCode: String,              // e.g., "GS-001"
    val sector: String,                // e.g., "Sector 4, West Ridge Estate"
    val plantedYear: Int,              // e.g., 2018
    val healthScore: Int,              // 0-100
    val harvestYearsRemaining: Int,    // Years until harvest
    val heartwoodPercentage: Int,      // 0-100
    val girthCm: Float,               // Current girth in cm
    val girthYoyCm: Float,            // Year-over-year girth change
    val soilType: String,             // e.g., "Loamy Sand"
    val soilPh: Float,                // e.g., 6.8
    val nitrogenLevel: String,        // "High", "Medium", "Low"
    val phosphorusLevel: String,      // "High", "Medium", "Low"
    val latitude: Double,
    val longitude: Double,
    val altitudeM: Int,
    val securityStatus: String,       // "Secure", "Warning", "Breach"
    val hasFence: Boolean,
    val hasCctv: Boolean,
    val imageUri: String? = null,     // Local file URI for tree photo
    val createdAt: Long = System.currentTimeMillis(),
    val farmerId: Long = 0            // Foreign key to user/farmer
)
