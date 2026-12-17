package com.example.lab7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.lab7.data.AppDatabase
import com.example.lab7.data.TaskRepository
import com.example.lab7.viewmodel.TaskViewModel
import com.example.lab7.ui.TaskListScreen

/** Запускает приложение в теме Material 3. */
class MainActivity : ComponentActivity() {
    /** Создаёт композицию при запуске Activity. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val factory = viewModelFactory {
            initializer {
                val database = AppDatabase.getInstance(applicationContext)
                TaskViewModel(TaskRepository(database.taskDao()))
            }
        }
        setContent {
            MaterialTheme {
                val model: TaskViewModel = viewModel(factory = factory)
                TaskListScreen(model)
            }
        }
    }
}
