package com.example.lab9.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entity, представляющий задачу в базе данных.
 *
 * @property id Уникальный идентификатор задачи (автогенерация).
 * @property title Название задачи.
 * @property isCompleted Статус выполнения задачи.
 * @property createdAt Время добавления задачи.
 * @property remoteId Идентификатор импортированной задачи, если он задан.
 *
 * @author Ковальчук Никита Алексеевич
 * @since 2026-09-03
 */
@Entity(tableName = "tasks", indices = [Index(value = ["remoteId"], unique = true)])
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val remoteId: Int? = null
)
