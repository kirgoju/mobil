package com.example.lab9.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.lab9.data.Task
import com.example.lab9.viewmodel.TaskViewModel

/** Показывает задачи, операции над списком и сообщения об ошибках. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(model: TaskViewModel, onSelect: (Int) -> Unit) {
    val tasks by model.tasks.collectAsState()
    val loading by model.isLoading.collectAsState()
    val error by model.errorMessage.collectAsState()
    val refreshing by model.isRefreshing.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    var showAddDialog by rememberSaveable { mutableStateOf(false) }
    var title by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()
    var scrollToNewTask by remember { mutableStateOf(false) }

    LaunchedEffect(tasks.firstOrNull()?.id) {
        if (scrollToNewTask && tasks.isNotEmpty()) {
            listState.scrollToItem(0)
            scrollToNewTask = false
        }
    }

    LaunchedEffect(error) {
        error?.let {
            snackbar.showSnackbar(it)
            model.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                actions = {
                    TextButton(onClick = model::refresh, enabled = !refreshing) { Text("Обновить") }
                },
                title = { Text("Список задач") }
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = { showAddDialog = true }) {
                Text("Добавить")
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            if (loading || refreshing) {
                CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally).padding(8.dp))
            }
            if (tasks.isEmpty() && !loading && !refreshing) {
                Text("Список задач пуст", Modifier.padding(vertical = 12.dp))
            }
            LazyColumn(
                state = listState,
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 88.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                    TaskItem(
                        task = task,
                        onSelect = { onSelect(task.id) },
                        onToggle = { model.toggleTaskCompletion(task) },
                        onDelete = { model.deleteTask(task) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Новая задача") },
            text = {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Название задачи") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    enabled = title.isNotBlank(),
                    onClick = {
                        scrollToNewTask = true
                        model.addTask(title)
                        title = ""
                        showAddDialog = false
                    }
                ) { Text("Добавить") }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Отмена") }
            }
        )
    }
}

/** Показывает задачу и позволяет отметить её выполнение или удалить. */
@Composable
private fun TaskItem(task: Task, onSelect: () -> Unit, onToggle: () -> Unit, onDelete: () -> Unit) {
    val swipe = rememberSwipeToDismissBoxState()
    LaunchedEffect(swipe.settledValue) {
        if (swipe.settledValue == SwipeToDismissBoxValue.EndToStart) {
            onDelete()
            swipe.reset()
        }
    }
    SwipeToDismissBox(
        state = swipe,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            Box(Modifier.fillMaxSize().padding(end = 12.dp), contentAlignment = Alignment.CenterEnd) {
                Text("Удалить")
            }
        }
    ) {
        Card {
            Row(
                Modifier.fillMaxWidth().padding(end = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(task.isCompleted, onCheckedChange = { onToggle() })
                Column(Modifier.weight(1f).clickable(onClick = onSelect)) {
                    Text(
                        text = task.title,
                        textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                    )
                }
                TextButton(onClick = onDelete) { Text("Удалить") }
            }
        }
    }
}
