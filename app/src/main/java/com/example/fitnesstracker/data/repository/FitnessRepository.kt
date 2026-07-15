package com.example.fitnesstracker.data.repository
import com.example.fitnesstracker.data.local.*
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
class FitnessRepository(private val dao: FitnessDao) {
 private val today get() = LocalDate.now().toString()
 fun workouts(): Flow<List<WorkoutEntity>> = dao.observeWorkouts(); fun steps(): Flow<StepsEntity?> = dao.observeSteps(today); fun calories(): Flow<CaloriesEntity?> = dao.observeCalories(today); fun water(): Flow<WaterEntity?> = dao.observeWater(today); fun profile(): Flow<UserProfileEntity?> = dao.observeProfile(); fun goals(): Flow<GoalEntity?> = dao.observeGoals()
 suspend fun workout(item: WorkoutEntity) = dao.saveWorkout(item); suspend fun remove(item: WorkoutEntity) = dao.deleteWorkout(item)
 suspend fun steps(count: Int) = dao.saveSteps(StepsEntity(today, count)); suspend fun calories(count: Int) = dao.saveCalories(CaloriesEntity(today, count)); suspend fun water(glasses: Int) = dao.saveWater(WaterEntity(today, glasses)); suspend fun profile(item: UserProfileEntity) = dao.saveProfile(item); suspend fun goals(item: GoalEntity) = dao.saveGoals(item); suspend fun reset() = dao.clearWorkouts()
}
