package com.gandhasiri.app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Park
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gandhasiri.app.ui.theme.*

/**
 * Shared top app bar matching the Stitch design.
 * Features: nature icon + "Gandha-Siri" branding + profile avatar.
 * Uses glassmorphic background with subtle border.
 */
@Composable
fun GandhaSiriTopAppBar(
    modifier: Modifier = Modifier,
    title: String = "Gandha-Siri",
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color(0xCCFFFAF8), // ~80% warm white
        tonalElevation = 0.dp,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Image(
                    painter = painterResource(id = com.gandhasiri.app.R.drawable.ic_logo),
                    contentDescription = "Gandha-Siri Logo",
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // Profile avatar placeholder
            // Box(
            //     modifier = Modifier
            //         .size(40.dp)
            //         .clip(CircleShape)
            //         .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            //         .border(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), CircleShape),
            //     contentAlignment = Alignment.Center
            // ) {
            //     Text(
            //         text = "👤",
            //         fontSize = 18.sp
            //     )
            // }
        }
    }
}
