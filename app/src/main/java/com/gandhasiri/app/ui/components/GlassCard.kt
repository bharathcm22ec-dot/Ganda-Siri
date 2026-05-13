package com.gandhasiri.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.gandhasiri.app.ui.theme.CardShapeLarge
import com.gandhasiri.app.ui.theme.GlassBackground
import com.gandhasiri.app.ui.theme.GlassBorder

/**
 * A glassmorphic card composable matching the Stitch design system.
 *
 * Uses semi-transparent background with a subtle white border
 * to simulate the frosted-glass effect from the design mockups.
 *
 * Note: Real backdrop-blur is not natively supported in Compose.
 * We approximate with a tinted translucent background.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = CardShapeLarge,
    backgroundColor: Color = GlassBackground,
    borderColor: Color = GlassBorder,
    borderWidth: Dp = 1.dp,
    contentPadding: Dp = 24.dp,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(backgroundColor, shape)
            .border(borderWidth, borderColor, shape)
            .padding(contentPadding),
        content = content
    )
}
