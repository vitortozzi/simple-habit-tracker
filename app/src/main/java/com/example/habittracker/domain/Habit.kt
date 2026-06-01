package com.example.habittracker.domain

import java.time.LocalDate
import java.util.UUID

data class Habit(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val streaks: List<LocalDate> = emptyList()
) {

    fun getLongestStreakInDays() : Int {
        val sorted = if (streaks.isNotEmpty()) streaks.sortedDescending() else streaks
        var streakCount = 0
        var expected = if(sorted.firstOrNull() == LocalDate.now()) {
            LocalDate.now()
        } else {
            LocalDate.now().minusDays(1)
        }

        for (date in streaks.sortedDescending()) {
            if(date == expected) {
                streakCount++
                expected = expected.minusDays(1)
            } else {
                break
            }
        }

        return streakCount
    }

    fun canStreakToday() : Boolean {
        return (streaks.contains(LocalDate.now())).not()
    }
}


