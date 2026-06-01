package com.example.habittracker.di

import com.example.habittracker.data.HabitRepositoryImpl
import com.example.habittracker.domain.HabitRepository

object ServiceLocator {
    val repository: HabitRepository = HabitRepositoryImpl()
}