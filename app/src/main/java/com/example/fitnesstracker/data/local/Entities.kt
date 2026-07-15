package com.example.fitnesstracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workouts") data class WorkoutEntity(@PrimaryKey(autoGenerate = true) val id: Long = 0, val name: String, val type: String, val durationMinutes: Int, val calories: Int, val distanceKm: Float, val notes: String, val timestamp: Long = System.currentTimeMillis())
@Entity(tableName = "steps") data class StepsEntity(@PrimaryKey val date: String, val count: Int)
@Entity(tableName = "calories") data class CaloriesEntity(@PrimaryKey val date: String, val burned: Int)
@Entity(tableName = "water") data class WaterEntity(@PrimaryKey val date: String, val glasses: Int)
@Entity(tableName = "weight") data class WeightEntity(@PrimaryKey val date: String, val kg: Float)
@Entity(tableName = "profile") data class UserProfileEntity(@PrimaryKey val id: Int = 1, val name: String = "Athlete", val age: Int = 28, val gender: String = "Prefer not to say", val heightCm: Float = 175f, val weightKg: Float = 70f, val fitnessGoal: String = "Stay active", val dailyTarget: Int = 8000)
@Entity(tableName = "goals") data class GoalEntity(@PrimaryKey val id: Int = 1, val stepsGoal: Int = 8000, val waterGoal: Int = 8, val caloriesGoal: Int = 500, val workoutMinutesGoal: Int = 30)
