package com.example.fitnesstracker.data.repository
import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
private val Context.dataStore by preferencesDataStore("fitness_settings")
data class Settings(val theme: String = "system", val notifications: Boolean = true)
class SettingsRepository(private val context: Context) {
 private val themeKey = stringPreferencesKey("theme"); private val notificationKey = booleanPreferencesKey("notifications")
 val settings = context.dataStore.data.map { Settings(it[themeKey] ?: "system", it[notificationKey] ?: true) }
 suspend fun theme(value: String) { context.dataStore.edit { it[themeKey] = value } }; suspend fun notifications(value: Boolean) { context.dataStore.edit { it[notificationKey] = value } }
}
