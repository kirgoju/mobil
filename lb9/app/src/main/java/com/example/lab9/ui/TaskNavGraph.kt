package com.example.lab9.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.lab9.data.Task
import com.example.lab9.viewmodel.TaskViewModel

/** Открывает детали задачи по идентификатору из навигационного маршрута. */
@Composable
fun TaskNavGraph(model: TaskViewModel) {
    val controller = rememberNavController()
    val tasks by model.tasks.collectAsState()
    val loading by model.isLoading.collectAsState()
    NavHost(controller, startDestination = "tasks") {
        composable("tasks") {
            TaskListScreen(model) { id -> controller.navigate("task/$id") }
        }
        composable("task/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
            val id = entry.arguments?.getInt("id")
            TaskDetailScreen(tasks.find { it.id == id }, loading, model::toggleTaskCompletion) {
                controller.popBackStack()
            }
        }
    }
}

/** Показывает название и статус задачи, позволяет отметить её выполнение. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TaskDetailScreen(task: Task?, loading: Boolean, onToggle: (Task) -> Unit, onBack: () -> Unit) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Детали задачи") },
            navigationIcon = { TextButton(onClick = onBack) { Text("Назад") } }
        )
    }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (loading) {
                CircularProgressIndicator()
            } else if (task == null) {
                Text("Задача недоступна")
            } else {
                Text(task.title, style = MaterialTheme.typography.headlineSmall)
                Text(if (task.isCompleted) "Выполнена" else "В работе")
                Button(onClick = { onToggle(task) }) {
                    Text(if (task.isCompleted) "Вернуть в работу" else "Отметить выполненной")
                }
            }
        }
    }
}
