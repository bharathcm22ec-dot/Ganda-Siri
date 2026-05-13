package com.gandhasiri.app.util

import androidx.compose.ui.graphics.Color
import com.gandhasiri.app.data.model.SandalwoodTree
import com.gandhasiri.app.ui.theme.*

data class HealthStatus(
    val color: Color,
    val label: String,
    val description: String
)

/**
 * Calculates a realistic health score based on soil and growth parameters.
 */
fun SandalwoodTree.calculateDerivedHealthScore(): Int {
    var score = 100
    
    // pH penalty (optimal 6.0 - 7.5)
    if (soilPh < 6.0f) score -= ((6.0f - soilPh) * 15).toInt()
    else if (soilPh > 7.5f) score -= ((soilPh - 7.5f) * 15).toInt()
    
    // Nutrient penalty
    when (nitrogenLevel) {
        "Medium" -> score -= 10
        "Low" -> score -= 30
    }
    
    when (phosphorusLevel) {
        "Medium" -> score -= 10
        "Low" -> score -= 30
    }
    
    // Girth YoY impact (Sandalwood grows ~3-5cm per year)
    if (girthYoyCm > 0 && girthYoyCm < 2.5f) score -= 15 // Stunted growth
    else if (girthYoyCm < 0) score -= 40 // Warning: Girth shrinkage (Health crisis)

    return score.coerceIn(0, 100)
}

/**
 * Returns health status metadata based on the percentage score.
 */
fun getHealthStatus(score: Int): HealthStatus {
    return when {
        score >= 90 -> HealthStatus(HealthExcellent, "Excellent", "Optimal growth conditions.")
        score >= 75 -> HealthStatus(HealthGood, "Good", "Normal growth, stable environment.")
        score >= 60 -> HealthStatus(HealthFair, "Fair", "Requires nutrient adjustment.")
        score >= 40 -> HealthStatus(HealthWeak, "Weak", "Stunted growth or poor soil.")
        else -> HealthStatus(HealthCritical, "Critical", "Immediate intervention required.")
    }
}
