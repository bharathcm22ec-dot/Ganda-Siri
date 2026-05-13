package com.gandhasiri.app.ui.screens.treedetail

import android.content.Intent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.gandhasiri.app.data.MockData
import com.gandhasiri.app.data.model.GrowthRecord
import com.gandhasiri.app.data.model.SandalwoodTree
import com.gandhasiri.app.ui.components.*
import com.gandhasiri.app.ui.theme.*
import com.gandhasiri.app.util.getHealthStatus
import androidx.compose.ui.layout.ContentScale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TreeDetailScreen(
    treeId: Long,
    onBackClick: () -> Unit,
    onUpdateLog: (Long) -> Unit,
    viewModel: TreeDetailViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    LaunchedEffect(treeId) {
        viewModel.loadTree(treeId)
    }

    val tree by viewModel.tree.collectAsStateWithLifecycle()
    val growthRecords by viewModel.growthRecords.collectAsStateWithLifecycle()
    val context = LocalContext.current
    
    var showLogDialog by remember { mutableStateOf(false) }
    
    if (tree == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val currentTree = tree!!

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Sandalwood #${currentTree.treeCode.removePrefix("GS-")}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.deleteTree(currentTree, onBackClick) }) {
                        Icon(Icons.Outlined.Delete, "Delete Tree", tint = MaterialTheme.colorScheme.error)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xB3FFFFFF))
            )
        },
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(start = 16.dp, end = 16.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HeroSection(currentTree)
            HealthScoreCard(currentTree)
            HarvestCard(currentTree)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                SecurityCard(currentTree, Modifier.weight(1f))
                GirthCard(currentTree, Modifier.weight(1f))
            }
            GrowthHistoryChart(growthRecords)
            SoilProfileCard(currentTree)
            GeospatialCard(currentTree)
            ActionBar(
                onUpdateLog = { showLogDialog = true },
                onShare = {
                    val sendIntent: Intent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, "Checking in on Sandalwood #${currentTree.treeCode} - Health: ${currentTree.healthScore}%")
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, null)
                    context.startActivity(shareIntent)
                }
            )
        }

        if (showLogDialog) {
            LogMeasurementDialog(
                tree = currentTree,
                onDismiss = { showLogDialog = false },
                onConfirm = { girth ->
                    viewModel.addGrowthRecord(
                        GrowthRecord(
                            treeId = currentTree.id,
                            year = 2024, // Current year
                            circumferenceCm = girth
                        )
                    )
                    showLogDialog = false
                }
            )
        }
    }
}

@Composable
private fun HeroSection(tree: SandalwoodTree) {
    val healthStatus = remember(tree.healthScore) { getHealthStatus(tree.healthScore) }
    
    Box(
        Modifier.fillMaxWidth().height(256.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(Brush.verticalGradient(listOf(Color(0xFF8B6914), Color(0xFF5D4037))))
    ) {
        if (tree.imageUri != null) {
            AsyncImage(
                model = tree.imageUri,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            Icon(Icons.Outlined.Park, null, tint = Color.White.copy(alpha = 0.1f),
                modifier = Modifier.size(200.dp).align(Alignment.TopEnd).offset(x = 40.dp, y = (-20).dp))
        }
        
        Box(Modifier.fillMaxSize().background(
            Brush.verticalGradient(
                listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f)), 
                startY = 100f
            )
        ))
        
        Column(Modifier.align(Alignment.BottomStart).padding(24.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatusChip("Planted ${tree.plantedYear}", backgroundColor = Color.White.copy(alpha = 0.2f), textColor = Color.White)
                StatusChip(
                    label = healthStatus.label,
                    backgroundColor = healthStatus.color, 
                    textColor = Color.White
                )
            }
            Spacer(Modifier.height(8.dp))
            Text("Sandalwood #${tree.treeCode.removePrefix("GS-")}", style = HeadlineXL, color = Color.White)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(Icons.Outlined.LocationOn, null, tint = Color.White.copy(alpha = 0.9f), modifier = Modifier.size(18.dp))
                Text(tree.sector, style = BodyMD, color = Color.White.copy(alpha = 0.9f))
            }
        }
    }
}

@Composable
private fun HealthScoreCard(tree: SandalwoodTree) {
    val healthStatus = remember(tree.healthScore) { getHealthStatus(tree.healthScore) }
    
    GlassCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), contentPadding = 24.dp) {
        Column(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("HEALTH SCORE", style = LabelLG, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("${tree.healthScore}%", style = HeadlineLG, color = healthStatus.color)
                }
                Box(Modifier.size(48.dp).background(healthStatus.color.copy(alpha = 0.15f), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center) {
                    Icon(Icons.Filled.Eco, null, tint = healthStatus.color)
                }
            }
            Spacer(Modifier.height(16.dp))
            HealthProgressBar(
                progress = tree.healthScore / 100f,
                height = 12.dp,
                trackColor = Color.White.copy(alpha = 0.5f),
                progressColor = healthStatus.color
            )
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(Modifier.size(6.dp).background(healthStatus.color, CircleShape))
                Text(healthStatus.description, style = LabelSM, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun HarvestCard(tree: SandalwoodTree) {
    GlassCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), contentPadding = 24.dp,
        backgroundColor = Color(0x66FFDBD0)) {
        Column(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("HARVEST", style = LabelLG, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("${tree.harvestYearsRemaining} Years", style = HeadlineLG, color = MaterialTheme.colorScheme.primary)
                }
                Box(Modifier.size(48.dp).background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center) {
                    Icon(Icons.Filled.HourglassTop, null, tint = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(5) { i ->
                        Box(Modifier.size(8.dp).background(
                            if (i < tree.heartwoodPercentage / 20) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), CircleShape))
                    }
                }
                Text("${tree.heartwoodPercentage}% Heartwood", style = LabelSM, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun SecurityCard(tree: SandalwoodTree, modifier: Modifier) {
    GlassCard(modifier.heightIn(min = 160.dp), shape = RoundedCornerShape(32.dp), contentPadding = 24.dp,
        backgroundColor = Color(0x1A5D4037)) {
        Column(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("SECURITY", style = LabelLG, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Box(Modifier.size(40.dp).background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center) {
                    Icon(Icons.Filled.VerifiedUser, null, tint = MaterialTheme.colorScheme.secondary)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(tree.securityStatus, style = HeadlineMD)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                if (tree.hasFence) SecurityTag("Fence")
                if (tree.hasCctv) SecurityTag("CCTV")
            }
        }
    }
}

@Composable
private fun SecurityTag(label: String) {
    Row(Modifier.background(Color.White.copy(alpha = 0.4f), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(Modifier.size(4.dp).background(MaterialTheme.colorScheme.secondary, CircleShape))
        Text(label.uppercase(), style = LabelSM.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold))
    }
}

@Composable
private fun GirthCard(tree: SandalwoodTree, modifier: Modifier) {
    GlassCard(modifier.heightIn(min = 160.dp), shape = RoundedCornerShape(32.dp), contentPadding = 24.dp,
        backgroundColor = Color(0x66FFDBD0)) {
        Column(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("GIRTH", style = LabelLG, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Box(Modifier.size(40.dp).background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center) {
                    Icon(Icons.Outlined.Straighten, null, tint = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("${tree.girthCm.toInt()} cm", style = HeadlineMD)
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(Icons.Outlined.TrendingUp, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                Text("+${tree.girthYoyCm.toInt()}cm (YOY)", style = LabelSM.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}

@Composable
private fun GrowthHistoryChart(records: List<GrowthRecord>) {
    val sortedRecords = remember(records) { records.sortedBy { it.year } }
    val maxVal = sortedRecords.maxOfOrNull { it.circumferenceCm } ?: 1f
    
    // Animation trigger
    var showBars by remember { mutableStateOf(false) }
    LaunchedEffect(records) {
        showBars = true
    }

    GlassCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), contentPadding = 24.dp) {
        Column(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Growth History", style = HeadlineMD)
                    Text("Annual circumference analysis", style = LabelSM, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Surface(shape = RoundedCornerShape(12.dp), color = Color.White.copy(alpha = 0.5f)) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Outlined.CalendarMonth, null, Modifier.size(20.dp))
                        Text("Past ${records.size}Y", style = LabelLG)
                    }
                }
            }
            Spacer(Modifier.height(32.dp))
            
            Row(Modifier.fillMaxWidth().height(260.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.Bottom) {
                sortedRecords.forEachIndexed { i, rec ->
                    val targetHeight = (rec.circumferenceCm / maxVal).coerceIn(0.05f, 1f)
                    val animatedHeight by animateFloatAsState(
                        targetValue = if (showBars) targetHeight else 0f,
                        animationSpec = tween(800, i * 100, FastOutSlowInEasing),
                        label = "bar"
                    )

                    Column(Modifier.weight(1f).fillMaxHeight(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                        Text(
                            text = "${rec.circumferenceCm.toInt()}",
                            style = LabelSM.copy(fontWeight = FontWeight.ExtraBold, fontSize = 11.sp),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(8.dp))
                        
                        Box(
                            Modifier
                                .fillMaxWidth(0.5f)
                                .height(180.dp * animatedHeight) // Fixed max height for the bar specifically
                                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                .background(
                                    Brush.verticalGradient(
                                        listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                                    )
                                )
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "'${rec.year % 100}",
                            style = LabelSM.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            
            Spacer(Modifier.height(24.dp))
            Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
            Spacer(Modifier.height(16.dp))
            
            // Legend
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Trunk Circumference (cm)",
                    style = LabelSM,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SoilProfileCard(tree: SandalwoodTree) {
    GlassCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), contentPadding = 24.dp, backgroundColor = Color(0x1A5D4037)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(80.dp).clip(RoundedCornerShape(16.dp)).background(Brush.linearGradient(listOf(Color(0xFF8B7355), Color(0xFF6B5340)))),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.Terrain, null, tint = Color.White.copy(alpha = 0.6f), modifier = Modifier.size(36.dp))
            }
            Column {
                Text("SOIL PROFILE", style = LabelLG, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("${tree.soilType} (pH ${tree.soilPh})", style = HeadlineMD.copy(fontSize = 18.sp))
                Text("${tree.nitrogenLevel} Nitrogen, ${tree.phosphorusLevel} Phosphorus", style = LabelSM, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun GeospatialCard(tree: SandalwoodTree) {
    GlassCard(Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), contentPadding = 24.dp, backgroundColor = Color(0x66FFDBD0)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(80.dp).clip(RoundedCornerShape(16.dp)).background(Brush.linearGradient(listOf(Color(0xFF4A7C59), Color(0xFF2D5A3D)))),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.Map, null, tint = Color.White.copy(alpha = 0.6f), modifier = Modifier.size(36.dp))
            }
            Column {
                Text("GEOSPATIAL", style = LabelLG, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("%.2f° N, %.2f° E".format(tree.latitude, tree.longitude), style = HeadlineMD.copy(fontSize = 18.sp))
                Text("Altitude: ${tree.altitudeM}m ASL", style = LabelSM, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun ActionBar(onUpdateLog: () -> Unit, onShare: () -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Button(onClick = onUpdateLog, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(16.dp), modifier = Modifier.weight(1f).height(56.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)) {
            Icon(Icons.Outlined.EditNote, null, Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text("Update Health Log", style = LabelLG)
        }
        OutlinedButton(onClick = onShare, shape = RoundedCornerShape(16.dp), modifier = Modifier.height(56.dp).width(56.dp),
            contentPadding = PaddingValues(0.dp), colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White.copy(alpha = 0.5f))) {
            Icon(Icons.Outlined.Share, "Share", tint = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
private fun LogMeasurementDialog(
    tree: SandalwoodTree,
    onDismiss: () -> Unit,
    onConfirm: (Float) -> Unit
) {
    var girth by remember { mutableStateOf(tree.girthCm.toString()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Log New Measurement", style = HeadlineMD) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Update the current trunk circumference for GS-${tree.treeCode.removePrefix("GS-")}.", style = BodyMD)
                OutlinedTextField(
                    value = girth,
                    onValueChange = { girth = it },
                    label = { Text("Girth (cm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { girth.toFloatOrNull()?.let { onConfirm(it) } },
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save Log")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(28.dp)
    )
}
