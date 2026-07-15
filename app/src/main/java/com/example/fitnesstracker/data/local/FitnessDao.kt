package com.example.fitnesstracker.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao interface FitnessDao {
 @Query("SELECT * FROM workouts ORDER BY timestamp DESC") fun observeWorkouts(): Flow<List<WorkoutEntity>>
 @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveWorkout(item: WorkoutEntity): Long
 @Delete suspend fun deleteWorkout(item: WorkoutEntity)
 @Query("SELECT * FROM steps WHERE date = :date") fun observeSteps(date: String): Flow<StepsEntity?>
 @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveSteps(item: StepsEntity)
 @Query("SELECT * FROM calories WHERE date = :date") fun observeCalories(date: String): Flow<CaloriesEntity?>
 @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveCalories(item: CaloriesEntity)
 @Query("SELECT * FROM water WHERE date = :date") fun observeWater(date: String): Flow<WaterEntity?>
 @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveWater(item: WaterEntity)
 @Query("SELECT * FROM profile WHERE id = 1") fun observeProfile(): Flow<UserProfileEntity?>
 @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveProfile(item: UserProfileEntity)
 @Query("SELECT * FROM goals WHERE id = 1") fun observeGoals(): Flow<GoalEntity?>
 @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveGoals(item: GoalEntity)
 @Query("DELETE FROM workouts") suspend fun clearWorkouts()
}
