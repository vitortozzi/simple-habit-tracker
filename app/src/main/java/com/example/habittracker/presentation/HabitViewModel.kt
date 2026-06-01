package com.example.habittracker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.di.ServiceLocator
import com.example.habittracker.domain.Habit
import com.example.habittracker.domain.HabitRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HabitViewModel(
    private val repository: HabitRepository = ServiceLocator.repository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        UiState()
    )
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getHabits().collect {
                _uiState.update { currentState ->
                    currentState.copy(
                        habits = it
                    )
                }
            }
        }
    }

    private val _dialogState = MutableStateFlow<DialogState>(DialogState.None)
    val dialogState = _dialogState.asStateFlow()

    fun checkHabit(habitId: String) {
        viewModelScope.launch {
            repository.checkHabit(habitId)
        }

    }

    fun onAddHabitTap() {
        _dialogState.update {
            DialogState.Visible
        }
    }

    fun onHabitDelete(id: String) {
        viewModelScope.launch {
            repository.deleteHabit(id)
        }
    }

    fun onDismissDialog() {
        _dialogState.update {
            DialogState.None
        }
    }

    fun addHabit(name: String) {
        viewModelScope.launch {
            repository.addHabit(Habit(
                name = name
            ))
            _dialogState.update {
                DialogState.None
            }
        }
    }
}