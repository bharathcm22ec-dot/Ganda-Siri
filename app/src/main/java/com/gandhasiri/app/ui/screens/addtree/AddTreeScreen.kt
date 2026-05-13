package com.gandhasiri.app.ui.screens.addtree

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import java.io.File
import androidx.hilt.navigation.compose.hiltViewModel
import com.gandhasiri.app.data.model.SandalwoodTree
import com.gandhasiri.app.ui.components.GlassCard
import com.gandhasiri.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTreeScreen(
    onBackClick: () -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AddTreeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var tempUri by remember { mutableStateOf<Uri?>(null) }
    
    val context = LocalContext.current

    // Helper to create a temp file URI
    fun createTempUri(): Uri? {
        return try {
            val directory = context.externalCacheDir ?: context.cacheDir
            val file = File.createTempFile("tree_capture_", ".jpg", directory).apply {
                createNewFile()
                deleteOnExit()
            }
            FileProvider.getUriForFile(context, "com.gandhasiri.app.provider", file)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            viewModel.onImageUriChange(tempUri?.toString())
        }
    }

    // Gallery launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> 
        if (uri != null) viewModel.onImageUriChange(uri.toString())
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add New Tree", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold)) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = MaterialTheme.colorScheme.primary)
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
            // Photo capture section
            GlassCard(
                modifier = Modifier.fillMaxWidth().height(220.dp),
                contentPadding = 0.dp
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    if (uiState.imageUri != null) {
                        Box(Modifier.fillMaxSize()) {
                            AsyncImage(
                                model = uiState.imageUri,
                                contentDescription = "Tree Preview",
                                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(32.dp)),
                                contentScale = ContentScale.Crop
                            )
                            // Change button overlay
                            Surface(
                                color = Color.Black.copy(alpha = 0.4f),
                                modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().clickable { 
                                    galleryLauncher.launch("image/*") 
                                }
                            ) {
                                Text(
                                    "Tap to change photo",
                                    style = LabelSM,
                                    color = Color.White,
                                    modifier = Modifier.padding(8.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(Icons.Outlined.CameraAlt, null, modifier = Modifier.size(56.dp),
                                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                            Text("Add Tree Photo", style = HeadlineMD.copy(fontSize = 18.sp), color = MaterialTheme.colorScheme.primary)
                            Text("Required for identity verification", style = LabelSM, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            
                            Spacer(Modifier.height(8.dp))
                            
                            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                Button(
                                    onClick = { 
                                        val uri = createTempUri()
                                        if (uri != null) {
                                            tempUri = uri
                                            try {
                                                cameraLauncher.launch(uri)
                                            } catch (_: Exception) {
                                                Toast.makeText(context, "Could not open camera", Toast.LENGTH_SHORT).show()
                                            }
                                        } else {
                                            Toast.makeText(context, "Storage error: Could not create temp file", Toast.LENGTH_SHORT).show()
                                        }
                                    }, 
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                ) {
                                    Icon(Icons.Outlined.PhotoCamera, null, Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Camera", style = LabelSM)
                                }
                                OutlinedButton(
                                    onClick = { galleryLauncher.launch("image/*") }, 
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Icon(Icons.Outlined.Collections, null, Modifier.size(18.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Gallery", style = LabelSM)
                                }
                            }
                        }
                    }
                }
            }

            // Tree Identity
            Text("Tree Identity", style = LabelLG, color = MaterialTheme.colorScheme.primary)
            FormField("Tree Code", uiState.treeCode, viewModel::onTreeCodeChange, "e.g., GS-150", error = uiState.errors["treeCode"])
            FormField("Sector / Location", uiState.sector, viewModel::onSectorChange, "e.g., Sector 4, West Ridge")
            FormField("Planted Year", uiState.plantedYear, viewModel::onPlantedYearChange, "e.g., 2020", keyboardType = KeyboardType.Number, error = uiState.errors["plantedYear"])

            // Measurements
            Text("Measurements", style = LabelLG, color = MaterialTheme.colorScheme.primary)
            FormField("Girth (cm)", uiState.girthCm, viewModel::onGirthChange, "e.g., 35", keyboardType = KeyboardType.Decimal, error = uiState.errors["girthCm"])

            // Soil Profile
            Text("Soil Profile", style = LabelLG, color = MaterialTheme.colorScheme.primary)
            FormField("Soil Type", uiState.soilType, viewModel::onSoilTypeChange, "e.g., Loamy Sand")
            FormField("Soil pH", uiState.soilPh, viewModel::onSoilPhChange, "e.g., 6.8", keyboardType = KeyboardType.Decimal, error = uiState.errors["soilPh"])

            // Location
            Text("Geospatial", style = LabelLG, color = MaterialTheme.colorScheme.primary)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FormField("Latitude", uiState.latitude, viewModel::onLatitudeChange, "12.97", modifier = Modifier.weight(1f), keyboardType = KeyboardType.Decimal, error = uiState.errors["latitude"])
                FormField("Longitude", uiState.longitude, viewModel::onLongitudeChange, "77.59", modifier = Modifier.weight(1f), keyboardType = KeyboardType.Decimal, error = uiState.errors["longitude"])
            }
            FormField("Altitude (m)", uiState.altitude, viewModel::onAltitudeChange, "920", keyboardType = KeyboardType.Number)

            Spacer(Modifier.height(8.dp))

            // Save button
            Button(
                onClick = { viewModel.validateAndSave(onSave) },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().height(56.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Icon(Icons.Outlined.Save, null, Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text("Save Tree", style = LabelLG.copy(fontSize = 16.sp))
            }
        }
    }
}

@Composable
private fun FormField(
    label: String, value: String, onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    error: String? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value, onValueChange = onValueChange,
            label = { Text(label) }, placeholder = { Text(placeholder) },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth(), singleLine = true,
            isError = error != null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                unfocusedContainerColor = Color.White.copy(alpha = 0.4f),
                focusedContainerColor = Color.White.copy(alpha = 0.6f)
            )
        )
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}
