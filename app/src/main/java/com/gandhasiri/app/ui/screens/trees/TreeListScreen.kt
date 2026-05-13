package com.gandhasiri.app.ui.screens.trees

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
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
fun TreeListScreen(
    onTreeClick: (Long) -> Unit,
    onAddTreeClick: () -> Unit,
    viewModel: TreeListViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val trees by viewModel.trees.collectAsStateWithLifecycle()
    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, // Reduced padding for consistency
                top = 16.dp, bottom = 100.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            item {
                Column(Modifier.padding(horizontal = 8.dp)) {
                    Text(
                        text = "Estate Inventory",
                        style = HeadlineMD,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "${trees.size} sandalwood trees across your estate",
                        style = BodyMD,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))
                }
            }

            // Summary card
            item {
                val healthyCount = try { trees.count { it.healthScore >= 80 } } catch (e: Exception) { 0 }
                val avgHealth = try { if (trees.isEmpty()) 0 else trees.map { it.healthScore }.average().toInt() } catch (e: Exception) { 0 }

                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = 20.dp,
                    borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        SummaryItem("Total", "${trees.size}", Icons.Outlined.Forest)
                        SummaryItem("Healthy", "$healthyCount", Icons.Outlined.Eco)
                        SummaryItem("Avg Health", "$avgHealth%", Icons.Outlined.Insights)
                    }
                }
                Spacer(Modifier.height(8.dp))
            }

            // Tree list - Using the exact same UI from Dashboard
            items(trees) { tree ->
                TreeCard(tree = tree, onClick = { onTreeClick(tree.id) })
            }
        }

        // FAB
        FloatingActionButton(
            onClick = onAddTreeClick,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 32.dp)
                .size(56.dp)
        ) {
            Icon(Icons.Filled.Add, "Add Tree", Modifier.size(24.dp))
        }
    }
}

@Composable
private fun SummaryItem(label: String, value: String, icon: ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(24.dp))
        Spacer(Modifier.height(4.dp))
        Text(value, style = HeadlineMD.copy(fontSize = 20.sp), color = MaterialTheme.colorScheme.primary)
        Text(label, style = LabelSM, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun TreeCard(tree: SandalwoodTree, onClick: () -> Unit) {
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
