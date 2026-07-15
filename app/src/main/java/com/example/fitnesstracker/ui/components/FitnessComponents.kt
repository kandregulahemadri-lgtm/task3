package com.example.fitnesstracker.ui.components
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
@Composable fun GradientBackground(content: @Composable () -> Unit) { Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(MaterialTheme.colorScheme.background, MaterialTheme.colorScheme.primary.copy(.14f), MaterialTheme.colorScheme.secondary.copy(.12f)))), content = { content() }) }
@Composable fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) { Card(modifier, shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(.87f)), elevation = CardDefaults.cardElevation(8.dp)) { Column(Modifier.fillMaxWidth().padding(18.dp), content = content) } }
@Composable fun ProgressRing(progress: Float, label: String, value: String, modifier: Modifier = Modifier) { val animated = animateFloatAsState(progress.coerceIn(0f, 1f), label = label); Box(modifier, contentAlignment = Alignment.Center) { CircularProgressIndicator(progress = { 1f }, color = MaterialTheme.colorScheme.primary.copy(.16f), strokeWidth = 11.dp); CircularProgressIndicator(progress = { animated.value }, strokeWidth = 11.dp); Column(horizontalAlignment = Alignment.CenterHorizontally) { Text(value, style = MaterialTheme.typography.titleLarge); Text(label, style = MaterialTheme.typography.labelSmall) } } }
