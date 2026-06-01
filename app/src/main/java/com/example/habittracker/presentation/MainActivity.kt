package com.example.habittracker.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.habittracker.domain.Habit
import com.example.habittracker.presentation.ui.theme.HabitTrackerTheme
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel : HabitViewModel by viewModels()
        setContent {
            HabitTrackerTheme {
                val uiState = viewModel.uiState.collectAsStateWithLifecycle()
                val dialogState = viewModel.dialogState.collectAsStateWithLifecycle()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = {
                                viewModel.onAddHabitTap()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                "Add Habit"
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier.fillMaxSize().padding(innerPadding)
                    ) {
                        Habits(
                            uiState.value.habits,
                            onHabitCheck = {
                                viewModel.checkHabit(it)
                            },
                            onHabitDelete = {
                                viewModel.onHabitDelete(it)
                            },
                        )
                        if(dialogState.value == DialogState.Visible) {
                            HabitDialog(
                                onAddHabit = { name ->
                                    viewModel.addHabit(name)
                                },
                                onDismissDialog = {
                                    viewModel.onDismissDialog()
                                }
                            )
                        }
                    }

                }
            }
        }
    }
}

@Composable
fun Habits(
    list: List<Habit>,
    onHabitCheck: (id: String) -> Unit,
    onHabitDelete: (id: String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn {
           items(
               list,
               key = { it.id },
           ) {
               HabitItem(
                   it,
                   onHabitCheck = onHabitCheck,
                   onHabitDelete = onHabitDelete
               )
           }
        }
    }
}

@Composable
fun HabitItem(
    habit: Habit,
    onHabitCheck: (id: String) -> Unit,
    onHabitDelete: (id: String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1.0f)
        ) {
            Text(habit.name)
            Text("Streaks: ${habit.getLongestStreakInDays()}")
        }
        Button (
            enabled = habit.canStreakToday(),
            onClick = {
                onHabitCheck(habit.id)
            }
        ) {
            Text("Done")
        }
        IconButton(
            onClick = {
                onHabitDelete(
                    habit.id
                )
            }
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete habit",
                tint = MaterialTheme.colorScheme.error
            )
        }
    }

}


@Preview(showBackground = true)
@Composable
fun HabitItemPreview() {
    HabitTrackerTheme {
        HabitItem(
            Habit(
                name = "Workout",
                streaks = listOf(
                    LocalDate.now().minusDays(1),
                    LocalDate.now().minusDays(2),
                    LocalDate.now().minusDays(3)
                ),
            ),
            onHabitCheck = {},
            onHabitDelete = {}
        )
    }
}

@Composable
fun HabitDialog(
    onAddHabit: (habitName: String) -> Unit,
    onDismissDialog: () -> Unit,
) {
    var habitName by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = {
            onDismissDialog()
        },
        confirmButton = {
            TextButton(
                enabled = habitName.isNotEmpty(),
                onClick = {
                    onAddHabit(habitName)
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onDismissDialog()
                }
            ) {
                Text("Cancel")
            }
        },
        title = {
            Text("New Habit")
        },
        text = {
            OutlinedTextField(
                value = habitName,
                onValueChange = {
                    habitName = it
                }
            )
        }
    )
}