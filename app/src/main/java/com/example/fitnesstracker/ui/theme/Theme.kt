package com.example.fitnesstracker.ui.theme
import android.os.Build
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
private val Light = lightColorScheme(primary = Color(0xFF087F73), secondary = Color(0xFF5B5FC7), tertiary = Color(0xFFFF7757), background = Color(0xFFF7FAF9))
private val Dark = darkColorScheme(primary = Color(0xFF66DBC9), secondary = Color(0xFFC4C5FF), tertiary = Color(0xFFFFB5A4), background = Color(0xFF101513))
private val Type = Typography(headlineLarge = androidx.compose.ui.text.TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 30.sp), titleLarge = androidx.compose.ui.text.TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp))
private val Shapes = Shapes(small = RoundedCornerShape(18.dp), medium = RoundedCornerShape(26.dp), large = RoundedCornerShape(34.dp))
@Composable fun FitnessTheme(mode: String, content: @Composable () -> Unit) { val context = LocalContext.current; val dark = mode == "dark" || (mode == "system" && androidx.compose.foundation.isSystemInDarkTheme()); val colors = if (Build.VERSION.SDK_INT >= 31) { if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context) } else if (dark) Dark else Light; MaterialTheme(colors, Type, Shapes, content) }
