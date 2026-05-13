package com.gandhasiri.app.ui.screens.security

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import android.content.Context
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import android.os.Vibrator
import android.os.VibrationEffect
import android.os.Build
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gandhasiri.app.ui.components.GlassCard
import com.gandhasiri.app.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SecurityScreen(
    onCallGuard: () -> Unit,
    onCallHQ: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        Color(0xFFFFF8F6),
                        Color(0xFFFFF0EC),
                        Color(0xFFF7EFED)
                    )
                )
            )
    ) {
        // Decorative background blurs
        Box(
            modifier = Modifier
                .offset(x = (-80).dp, y = 200.dp)
                .size(320.dp)
                .background(
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.05f),
                    CircleShape
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = 80.dp, y = 100.dp)
                .size(380.dp)
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.05f),
                    CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp)
                .padding(top = 16.dp, bottom = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            StatusIndicator()
            PanicButton()
            InstructionSection()
            ActionCards(onCallGuard = onCallGuard, onCallHQ = onCallHQ)
        }
    }
}

@Composable
private fun StatusIndicator() {
    val pulseAnim = rememberInfiniteTransition(label = "statusPulse")
    val pulseAlpha by pulseAnim.animateFloat(
        initialValue = 1f,
        targetValue = 0.4f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.45f),
        modifier = Modifier.border(1.dp, Color.White.copy(alpha = 0.6f), RoundedCornerShape(50))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        MaterialTheme.colorScheme.secondary.copy(alpha = pulseAlpha),
                        CircleShape
                    )
            )
            Text(
                text = "SYSTEM ONLINE: ALL CLEAR",
                style = LabelLG.copy(
                    fontSize = 10.sp,
                    letterSpacing = 1.5.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PanicButton() {
    val infiniteTransition = rememberInfiniteTransition(label = "panicPulse")
    val context = LocalContext.current
    val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    
    fun triggerVibration(duration: Long) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(duration, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(duration)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    var isPressed by remember { mutableStateOf(false) }
    val holdProgress = remember { Animatable(0f) }

    // Pulsing background rings
    val scale1 by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.6f,
        animationSpec = infiniteRepeatable(tween(2000, easing = FastOutSlowInEasing), RepeatMode.Restart),
        label = "pulseScale1"
    )
    val alpha1 by infiniteTransition.animateFloat(
        initialValue = 0.5f, targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(2000, easing = FastOutSlowInEasing), RepeatMode.Restart),
        label = "pulseAlpha1"
    )

    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.92f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "pressScale"
    )

    // Hold logic
    LaunchedEffect(isPressed) {
        if (isPressed) {
            // ─── Ticking Haptics ───
            val hapticTicks = launch {
                try {
                    repeat(3) {
                        delay(1000)
                        triggerVibration(50) // Short tick
                    }
                } catch (e: Exception) { /* Cancelled on release */ }
            }

            holdProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(3000, easing = LinearEasing)
            )
            
            hapticTicks.cancel()

            // ─── Final Confirmation Haptics ───
            triggerVibration(200) // Strong burst
            
            Toast.makeText(context, "EMERGENCY ALERT SENT!", Toast.LENGTH_SHORT).show()
            isPressed = false // Reset after trigger
        } else {
            holdProgress.animateTo(0f, tween(300))
        }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(320.dp)
    ) {
        // Pulse ring
        Box(
            modifier = Modifier
                .size(288.dp)
                .scale(scale1)
                .background(MaterialTheme.colorScheme.error.copy(alpha = alpha1 * 0.3f), CircleShape)
        )
        
        // Main button
        Box(
            modifier = Modifier
                .size(288.dp)
                .scale(pressScale)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            // Lerp colors based on hold progress
                            Color(0xFFEF4444), // Red 500
                            Color(0xFF7F1D1D)  // Red 900
                        )
                    )
                )
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            isPressed = true
                            tryAwaitRelease()
                            isPressed = false
                        }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            // Charging Overlay (Circular Border)
            CircularProgressIndicator(
                progress = { holdProgress.value },
                modifier = Modifier.size(280.dp),
                color = Color.White,
                strokeWidth = 12.dp,
                trackColor = Color.White.copy(alpha = 0.1f),
                strokeCap = StrokeCap.Round
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Warning,
                    contentDescription = "Emergency",
                    tint = Color.White,
                    modifier = Modifier.size(96.dp)
                )
                Text(
                    text = if (holdProgress.value > 0.1f) "HOLDING..." else "PANIC",
                    style = HeadlineMD.copy(
                        letterSpacing = 4.sp,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = Color.White
                )
                
                // Dynamic progress bar inside button
                Box(
                    modifier = Modifier
                        .width(64.dp)
                        .height(6.dp)
                        .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(50))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(holdProgress.value)
                            .fillMaxHeight()
                            .background(Color.White, RoundedCornerShape(50))
                    )
                }
            }
        }
    }
}

@Composable
private fun InstructionSection() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("Emergency Alert", style = HeadlineMD.copy(fontSize = 20.sp), color = MaterialTheme.colorScheme.primary)
        Text("Press and hold for 3 seconds to trigger\nimmediate response.", style = BodyMD.copy(fontSize = 14.sp), color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f), textAlign = TextAlign.Center, lineHeight = 22.sp)
    }
}

@Composable
private fun ActionCards(onCallGuard: () -> Unit, onCallHQ: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        var alertNeighbors by remember { mutableStateOf(true) }
        GlassCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), contentPadding = 20.dp, backgroundColor = Color.White.copy(alpha = 0.45f)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Box(modifier = Modifier.size(56.dp).background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Outlined.Campaign, null, tint = MaterialTheme.colorScheme.secondary)
                    }
                    Column {
                        Text("Alert Neighbors", style = BodyMD.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                        Text("Estate-wide broadcast", style = LabelSM.copy(fontSize = 11.sp), color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f))
                    }
                }
                Switch(checked = alertNeighbors, onCheckedChange = { alertNeighbors = it }, colors = SwitchDefaults.colors(checkedTrackColor = MaterialTheme.colorScheme.secondaryContainer, checkedThumbColor = Color.White))
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            GlassCard(modifier = Modifier.weight(1f).clickable { onCallGuard() }, shape = RoundedCornerShape(32.dp), contentPadding = 20.dp, backgroundColor = Color.White.copy(alpha = 0.45f)) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(modifier = Modifier.size(48.dp).background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Icon(Icons.Outlined.LocalPolice, null, tint = MaterialTheme.colorScheme.onPrimaryContainer) }
                    Text("Forest Guard", style = BodyMD.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                }
            }
            GlassCard(modifier = Modifier.weight(1f).clickable { onCallHQ() }, shape = RoundedCornerShape(32.dp), contentPadding = 20.dp, backgroundColor = Color.White.copy(alpha = 0.45f)) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(modifier = Modifier.size(48.dp).background(MaterialTheme.colorScheme.surfaceContainerHighest, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Icon(Icons.Outlined.SupportAgent, null, tint = MaterialTheme.colorScheme.primary) }
                    Text("Estate HQ", style = BodyMD.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}
