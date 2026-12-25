package com.example.lab9.data.remote

import kotlinx.serialization.Serializable

/** Представление задачи из JSONPlaceholder. */
@Serializable
data class TaskDTO(val id: Int, val title: String, val completed: Boolean)
