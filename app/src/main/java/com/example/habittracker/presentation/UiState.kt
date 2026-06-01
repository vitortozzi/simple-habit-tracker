package com.example.habittracker.presentation

import com.example.habittracker.domain.Habit

data class UiState(
    val habits: List<Habit> = emptyList()
)

sealed interface DialogState {
    object None : DialogState
    object Visible  : DialogState
}
