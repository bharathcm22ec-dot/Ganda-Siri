package com.gandhasiri.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val GandhaSiriShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

// ─── Named shape constants for design consistency ───
val CardShape = RoundedCornerShape(24.dp)
val CardShapeLarge = RoundedCornerShape(32.dp)
val ButtonShape = RoundedCornerShape(16.dp)
val ChipShape = RoundedCornerShape(9999.dp) // full/pill
val InputShape = RoundedCornerShape(12.dp)
val BottomNavShape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
val HeroImageShape = RoundedCornerShape(32.dp)
