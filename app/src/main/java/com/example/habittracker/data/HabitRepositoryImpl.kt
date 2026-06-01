package com.example.habittracker.data

import com.example.habittracker.domain.Habit
import com.example.habittracker.domain.HabitRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import java.time.LocalDate

class HabitRepositoryImpl : HabitRepository {

    private val habits = MutableStateFlow(
        listOf(
            Habit(
                name = "Workout",
                streaks = listOf(
                    LocalDate.now().minusDays(1),
                    LocalDate.now().minusDays(2),
                    LocalDate.now().minusDays(3)
                )
            ),
            Habit(
                name = "Study",
                streaks = emptyList()
            ),
            Habit(
                name = "Meditate",
                streaks = emptyList()
            )
        )
    )


    override fun getHabits(): Flow<List<Habit>> {
        return habits.asStateFlow()
    }

    override suspend fun updateHabit(habit: Habit) {
        withContext(Dispatchers.Default) {
            habits.update { currentHabits ->
                currentHabits.map {
                    if(it.id == habit.id) {
                        habit
                    } else it
                }
            }
        }
    }

    override suspend fun addHabit(habit: Habit) {
        habits.update {
            it.plus(habit)
        }
    }

    override suspend fun deleteHabit(id: String) {
        withContext(Dispatchers.Default) {
            habits.update { currentHabits ->
                currentHabits.filter { it.id != id }
            }
        }
    }

    override suspend fun checkHabit(habitId: String) {
        withContext(Dispatchers.Default) {
            habits.update { currentHabits ->
                currentHabits.map {
                    if (it.id == habitId) {
                        it.copy(
                            streaks = it.streaks.plus(LocalDate.now())
                        )
                    } else it
                }
            }
        }
    }


}