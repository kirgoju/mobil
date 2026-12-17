package com.example.lab7.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) для работы с задачами.
 *
 * @author Ковальчук Никита Алексеевич
 * @since 2026-09-03
 */
@Dao
interface TaskDao {
    /** Сохраняет новые сетевые задачи, сохраняя локальные изменения. */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(tasks: List<Task>)

    /** Переключает статус по актуальной записи базы. */
    @Query("UPDATE tasks SET isCompleted = NOT isCompleted WHERE id = :id")
    suspend fun toggle(id: Int)

    /**
     * Добавить новую задачу в базу данных.
     *
     * @param task Задача для добавления.
     * @return ID добавленной задачи.
     */
    @Insert
    suspend fun insert(task: Task): Long

    /**
     * Обновить существующую задачу.
     *
     * @param task Задача с обновлёнными данными.
     */
    @Update
    suspend fun update(task: Task)

    /**
     * Удалить задачу из базы данных.
     *
     * @param task Задача для удаления.
     */
    @Delete
    suspend fun delete(task: Task)

    /**
     * Получить все задачи в виде Flow (реактивное обновление).
     *
     * @return Поток списка всех задач, отсортированных по дате создания.
     */
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<Task>>

    /**
     * Получить задачи по статусу выполнения.
     *
     * @param isCompleted Статус выполнения.
     * @return Поток списка задач с указанным статусом.
     */
    @Query("SELECT * FROM tasks WHERE isCompleted = :isCompleted")
    fun getTasksByStatus(isCompleted: Boolean): Flow<List<Task>>
}
