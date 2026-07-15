package com.example.fitnesstracker
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.fitnesstracker.data.local.FitnessDatabase
import com.example.fitnesstracker.data.repository.*
import com.example.fitnesstracker.ui.navigation.AppNavigation
import com.example.fitnesstracker.ui.theme.FitnessTheme
import com.example.fitnesstracker.ui.viewmodel.*
class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { val context = LocalContext.current.applicationContext; val db = remember { Room.databaseBuilder(context, FitnessDatabase::class.java, "fitness.db").build() }; val fitness: FitnessViewModel = viewModel(factory = FitnessViewModelFactory(FitnessRepository(db.dao()))); val settings: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(SettingsRepository(context))); val values by settings.settings.collectAsState(); FitnessTheme(values.theme) { AppNavigation(fitness, settings) } } } }
