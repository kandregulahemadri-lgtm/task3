package com.example.fitnesstracker.data.local
import androidx.room.Database
import androidx.room.RoomDatabase
@Database(entities = [WorkoutEntity::class, StepsEntity::class, CaloriesEntity::class, WaterEntity::class, WeightEntity::class, UserProfileEntity::class, GoalEntity::class], version = 1, exportSchema = false)
abstract class FitnessDatabase : RoomDatabase() { abstract fun dao(): FitnessDao }
