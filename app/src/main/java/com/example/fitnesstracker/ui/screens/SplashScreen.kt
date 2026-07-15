package com.example.fitnesstracker.ui.screens
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import com.example.fitnesstracker.ui.components.GradientBackground
import kotlinx.coroutines.delay
@Composable fun SplashScreen(done: () -> Unit) { var start by remember { mutableStateOf(false) }; val scale by animateFloatAsState(if (start) 1f else .55f, spring(dampingRatio = .55f), label = "logo"); LaunchedEffect(Unit) { start = true; delay(1100); done() }; GradientBackground { Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) { Surface(Modifier.size(112.dp).scale(scale), shape = MaterialTheme.shapes.large, color = MaterialTheme.colorScheme.primary, shadowElevation = 16.dp) { Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.DirectionsRun, null, Modifier.size(60.dp), tint = MaterialTheme.colorScheme.onPrimary) } }; Spacer(Modifier.height(20.dp)); Text("Fitness Tracker", style = MaterialTheme.typography.headlineLarge); Text("Every move counts") } } }
