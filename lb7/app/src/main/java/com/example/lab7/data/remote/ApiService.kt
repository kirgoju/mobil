package com.example.lab7.data.remote

import retrofit2.http.GET

/**
 * Интерфейс для взаимодействия с удалённым API.
 * Retrofit автоматически генерирует реализацию.
 *
 * @author Ковальчук Никита Алексеевич
 * @since 2026-09-03
 */
interface ApiService {

    /**
     * Получить список всех задач.
     *
     * @return Список задач в формате TaskDTO.
     */
    @GET("todos")
    suspend fun getTasks(): List<TaskDTO>
}
