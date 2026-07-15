package com.example.fitnesstracker.ui.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.data.repository.Settings
import com.example.fitnesstracker.data.repository.SettingsRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
class SettingsViewModel(private val repo: SettingsRepository) : ViewModel() { val settings: StateFlow<Settings> = repo.settings.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), Settings()); fun theme(value: String) = viewModelScope.launch { repo.theme(value) }; fun notifications(value: Boolean) = viewModelScope.launch { repo.notifications(value) } }
class SettingsViewModelFactory(private val repo: SettingsRepository) : ViewModelProvider.Factory { @Suppress("UNCHECKED_CAST") override fun <T : ViewModel> create(modelClass: Class<T>): T = SettingsViewModel(repo) as T }
