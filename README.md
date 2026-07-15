# FitnessTracker

An offline-first premium fitness companion built with Kotlin, Jetpack Compose, Material 3, Room, DataStore, Navigation Compose, Coroutines, StateFlow, and MVVM.

## Features

- Animated splash and responsive, glassmorphism dashboard
- Manual steps, calories, water, BMI, and profile tracking
- Full workout create, update-ready persistence, delete, search history, and activity statistics
- Room tables for workouts, steps, calories, water, weight, profile, and goals
- DataStore-powered system/light/dark theme and reminder preference
- Completely offline; no network permission required

## Run

Open `FitnessTracker` in Android Studio (JDK 17, SDK 35), wait for Gradle sync, then run on an Android API 24+ emulator or device.

## Architecture

`Room DAOs → repositories → StateFlow ViewModels → Compose screens`.
