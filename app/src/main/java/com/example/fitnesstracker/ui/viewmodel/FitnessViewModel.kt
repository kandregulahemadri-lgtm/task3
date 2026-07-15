package com.example.fitnesstracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.data.local.*
import com.example.fitnesstracker.data.repository.FitnessRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class DashboardState(val steps: Int = 0, val calories: Int = 0, val water: Int = 0, val goals: GoalEntity = GoalEntity(), val profile: UserProfileEntity = UserProfileEntity(), val workouts: List<WorkoutEntity> = emptyList())
class FitnessViewModel(private val repo: FitnessRepository) : ViewModel() {
 val dashboard: StateFlow<DashboardState> = combine(repo.steps(), repo.calories(), repo.water(), repo.goals(), repo.profile(), repo.workouts()) { steps, calories, water, goals, profile, workouts -> DashboardState(steps?.count ?: 0, calories?.burned ?: 0, water?.glasses ?: 0, goals ?: GoalEntity(), profile ?: UserProfileEntity(), workouts) }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DashboardState())
 fun steps(value: Int) = viewModelScope.launch { repo.steps(value) }; fun water(value: Int) = viewModelScope.launch { repo.water(value) }; fun calories(value: Int) = viewModelScope.launch { repo.calories(value) }; fun workout(item: WorkoutEntity) = viewModelScope.launch { repo.workout(item) }; fun remove(item: WorkoutEntity) = viewModelScope.launch { repo.remove(item) }; fun profile(item: UserProfileEntity) = viewModelScope.launch { repo.profile(item) }; fun goals(item: GoalEntity) = viewModelScope.launch { repo.goals(item) }; fun reset() = viewModelScope.launch { repo.reset() }
}
class FitnessViewModelFactory(private val repo: FitnessRepository) : ViewModelProvider.Factory { @Suppress("UNCHECKED_CAST") override fun <T : ViewModel> create(modelClass: Class<T>): T = FitnessViewModel(repo) as T }
