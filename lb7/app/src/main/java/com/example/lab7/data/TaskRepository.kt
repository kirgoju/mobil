package com.example.lab7.data

import com.example.lab7.data.remote.RetrofitClient

/** Предоставляет ViewModel доступ к локальным задачам. */
class TaskRepository(private val taskDao: TaskDao) {
    /** Наблюдает за списком задач. */
    fun getAllTasks() = taskDao.getAllTasks()

    /** Добавляет локальную запись. */
    suspend fun insertTask(title: String) = taskDao.insert(Task(title = title))

    /** Удаляет запись из локального списка. */
    suspend fun deleteTask(task: Task) = taskDao.delete(task)

    /** Переключает статус выполнения. */
    suspend fun toggleTaskCompletion(task: Task) = taskDao.toggle(task.id)

    /** Загружает задачи из API и сохраняет новые записи одним вызовом DAO. */
    suspend fun fetchTasksFromNetwork() {
        val tasks = RetrofitClient.apiService.getTasks().map { dto ->
            Task(title = dto.title, isCompleted = dto.completed, remoteId = dto.id)
        }
        taskDao.insertAll(tasks)
    }
}
