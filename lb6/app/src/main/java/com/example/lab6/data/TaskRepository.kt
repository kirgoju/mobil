package com.example.lab6.data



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

}
