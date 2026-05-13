package com.gandhasiri.app.ui.screens.dashboard

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gandhasiri.app.data.MockData
import com.gandhasiri.app.data.model.SandalwoodTree
import com.gandhasiri.app.ui.components.*
import com.gandhasiri.app.ui.theme.*
import com.gandhasiri.app.util.getHealthStatus

@Composable
fun DashboardScreen(
    onTreeClick: (Long) -> Unit,
    onAddTreeClick: () -> Unit,
    onSeeAllClick: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val trees by viewModel.allTrees.collectAsStateWithLifecycle()
    val count by viewModel.treeCount.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp)
                .padding(top = 8.dp, bottom = 32.dp)
        ) {
            Text(
                text = "Dashboard",
                style = HeadlineXL,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 16.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ─── Bento Grid Stats ───
            BentoStatsGrid(trees = trees, totalCount = count)

            Spacer(modifier = Modifier.height(24.dp))

            // ─── Map Visualization Card ───
            MapCard(trees = trees, onTreeClick = onTreeClick)
        }

        // ─── Floating Action Button ───
        FloatingActionButton(
            onClick = onAddTreeClick,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 10.dp, bottom = 30.dp)
                .size(56.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Add Tree",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
private fun WelcomeHero() {
    Column {
        Text(
            text = "Welcome back!",
            style = HeadlineMD,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Your sandalwood estate is currently thriving.",
            style = BodyMD,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun BentoStatsGrid(trees: List<SandalwoodTree>, totalCount: Int) {
    val avgHealth = if (trees.isEmpty()) 0 else (trees.map { it.healthScore }.average()).toInt()
    // Simulated moisture based on soil types (Loamy sand usually holds less moisture than clay, etc)
    val moisture = if (trees.isEmpty()) 0 else 68 

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Estate Health Card (full width)
        GlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 160.dp),
            contentPadding = 24.dp,
            borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Insights,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(32.dp)
                    )
                    StatusChip(
                        label = when {
                            avgHealth >= 80 -> "Optimal"
                            avgHealth >= 60 -> "Caution"
                            else -> "Warning"
                        },
                        backgroundColor = when {
                            avgHealth >= 80 -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)
                            avgHealth >= 60 -> Color(0xFFF59E0B).copy(alpha = 0.1f)
                            else -> MaterialTheme.colorScheme.error.copy(alpha = 0.1f)
                        },
                        textColor = when {
                            avgHealth >= 80 -> MaterialTheme.colorScheme.secondary
                            avgHealth >= 60 -> Color(0xFFF59E0B)
                            else -> MaterialTheme.colorScheme.error
                        }
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "ESTATE HEALTH",
                    style = LabelLG,
                    color = MaterialTheme.colorScheme.outline
                )
                Text(
                    text = "$avgHealth%",
                    style = HeadlineXL,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Two small cards row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Total Trees
            SmallStatCard(
                icon = Icons.Outlined.Forest,
                iconTint = MaterialTheme.colorScheme.primary,
                label = "TOTAL TREES",
                value = "$totalCount",
                modifier = Modifier.weight(1f)
            )
            // Moisture
            SmallStatCard(
                icon = Icons.Outlined.WaterDrop,
                iconTint = MaterialTheme.colorScheme.secondary,
                label = "MOISTURE",
                value = "$moisture%",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun SmallStatCard(
    icon: ImageVector,
    iconTint: Color,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.heightIn(min = 120.dp),
        contentPadding = 24.dp,
        borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = label,
                style = LabelSM,
                color = MaterialTheme.colorScheme.outline
            )
            Text(
                text = value,
                style = HeadlineMD,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun MapCard(trees: List<SandalwoodTree>, onTreeClick: (Long) -> Unit) {
    if (trees.isEmpty()) return
    
    // Calculate bounding box for normalization
    val minLat = trees.minOf { it.latitude }
    val maxLat = trees.maxOf { it.latitude }
    val minLng = trees.minOf { it.longitude }
    val maxLng = trees.maxOf { it.longitude }
    
    val latRange = (maxLat - minLat).coerceAtLeast(0.0001)
    val lngRange = (maxLng - minLng).coerceAtLeast(0.0001)

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp),
        contentPadding = 0.dp,
        borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // ─── Real Satellite Map Image ───
            Image(
                painter = painterResource(id = com.gandhasiri.app.R.drawable.sandalwood_map),
                contentDescription = "Satellite Estate Map",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // ─── Tree Markers Overlay ───
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp)
            ) {
                trees.forEach { tree ->
                    // Map lat/lng to 0..1 relative coordinates
                    val x = ((tree.longitude - minLng) / lngRange).toFloat()
                    val y = (1f - ((tree.latitude - minLat) / latRange)).toFloat()
                    
                    PulsingMarker(
                        tree = tree,
                        modifier = Modifier
                            .align(BiasAlignment(
                                horizontalBias = (x * 2) - 1f,
                                verticalBias = (y * 2) - 1f
                            )),
                        onClick = { onTreeClick(tree.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PulsingMarker(
    tree: SandalwoodTree,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "markerPulse")
    
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 2.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scale"
    )
    
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "alpha"
    )

    val markerColor = remember(tree.healthScore) { getHealthStatus(tree.healthScore).color }

    Box(
        modifier = modifier
            .size(32.dp)
            .clickable(
                onClick = onClick,
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                indication = null
            ),
        contentAlignment = Alignment.Center
    ) {
        // Pulse ring
        Box(
            modifier = Modifier
                .size(12.dp)
                .scale(scale)
                .background(markerColor.copy(alpha = alpha), CircleShape)
        )
        
        // Core dot
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(Color.White, CircleShape)
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(markerColor, CircleShape)
            )
        }
    }
}

@Composable
private fun SaplingHealthSection(
    trees: List<SandalwoodTree>,
    onTreeClick: (Long) -> Unit,
    onSeeAllClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Sapling Health",
            style = HeadlineMD,
            color = MaterialTheme.colorScheme.primary
        )
        TextButton(onClick = onSeeAllClick) {
            Text(
                text = "See All",
                style = LabelLG,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        trees.take(3).forEach { tree ->
            TreeHealthCard(
                tree = tree,
                onClick = { onTreeClick(tree.id) }
            )
        }
    }
}

@Composable
private fun TreeHealthCard(
    tree: SandalwoodTree,
    onClick: () -> Unit
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        contentPadding = 16.dp,
        borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Left: Circular Health Indicator
            CircularHealthIndicator(
                progress = tree.healthScore / 100f,
                healthScore = tree.healthScore
            )

            // Middle: Identity and Metrics
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tree.treeCode,
                    style = HeadlineMD.copy(fontSize = 18.sp),
                    color = MaterialTheme.colorScheme.primary
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MetricTag(
                        icon = Icons.Outlined.Straighten,
                        value = "${tree.girthCm.toInt()} cm",
                        label = "Girth"
                    )
                    MetricTag(
                        icon = Icons.Outlined.CalendarToday,
                        value = "${tree.plantedYear}",
                        label = "Age"
                    )
                    MetricTag(
                        icon = Icons.Outlined.Park,
                        value = "${tree.heartwoodPercentage}%",
                        label = "Heartwood"
                    )
                }
            }

            // Right: Chevron
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.3f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun CircularHealthIndicator(
    progress: Float,
    healthScore: Int,
    modifier: Modifier = Modifier
) {
    val indicatorColor = remember(healthScore) { getHealthStatus(healthScore).color }

    Box(
        modifier = modifier.size(56.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxSize(),
            color = indicatorColor,
            strokeWidth = 4.dp,
            trackColor = indicatorColor.copy(alpha = 0.1f),
            strokeCap = StrokeCap.Round
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$healthScore%",
                style = LabelLG.copy(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.sp
                ),
                color = indicatorColor
            )
        }
    }
}

@Composable
private fun MetricTag(
    icon: ImageVector,
    value: String,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(12.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
        )
        Text(
            text = value,
            style = LabelSM.copy(fontSize = 11.sp, fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
