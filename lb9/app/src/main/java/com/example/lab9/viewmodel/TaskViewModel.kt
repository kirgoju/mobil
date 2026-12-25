package com.example.lab9.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab9.data.Task
import com.example.lab9.data.TaskRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/** Публикует список из Room и выполняет команды пользователя. */
class TaskViewModel(private val repository: TaskRepository) : ViewModel() {
    private val message = MutableStateFlow<String?>(null)
    val errorMessage = message.asStateFlow()
    private val loading = MutableStateFlow(true)
    val isLoading = loading.asStateFlow()
    val tasks = repository.getAllTasks()
        .catch {
            message.value = "Не удалось прочитать список задач."
            emit(emptyList())
        }
        .onEach { loading.value = false }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val refreshing = MutableStateFlow(false)
    val isRefreshing = refreshing.asStateFlow()

    init {
        refresh()
    }

    /** Добавляет задачу с непустым названием. */
    fun addTask(title: String) {
        val trimmed = title.trim()
        if (trimmed.isNotEmpty()) write { repository.insertTask(trimmed) }
    }

    /** Удаляет выбранную задачу. */
    fun deleteTask(task: Task) = write { repository.deleteTask(task) }

    /** Меняет статус выбранной задачи. */
    fun toggleTaskCompletion(task: Task) = write { repository.toggleTaskCompletion(task) }

    /** Убирает показанное сообщение. */
    fun clearError() {
        message.value = null
    }

    /** Выполняет запись в области ViewModel. */
    private fun write(action: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                action()
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                message.value = "Не удалось сохранить изменение."
            }
        }
    }

    /** Загружает сетевые задачи и переводит ошибку в сообщение интерфейса. */
    fun refresh() {
        if (refreshing.value) return
        refreshing.value = true
        viewModelScope.launch {
            try {
                repository.fetchTasksFromNetwork()
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                message.value = "Не удалось обновить задачи. Попробуйте ещё раз."
            } finally {
                refreshing.value = false
            }
        }
    }
}
