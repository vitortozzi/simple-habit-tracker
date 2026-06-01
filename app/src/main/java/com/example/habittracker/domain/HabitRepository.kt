package com.example.habittracker.domain

import kotlinx.coroutines.flow.Flow

interface HabitRepository {
    fun getHabits(): Flow<List<Habit>>
    suspend fun updateHabit(habit: Habit)
    suspend fun addHabit(habit: Habit)
    suspend fun deleteHabit(id: String)
    suspend fun checkHabit(habitId: String)
}