package com.example.counter.data

/**
 * Состояние счётчика.
 *
 * @property count Текущее значение счётчика.
 * @property step Шаг изменения счётчика.
 * @property maxValue Максимальное допустимое значение.
 * @property history Последние значения счётчика.
 * @property isLoading Загружается ли начальное значение.
 *
 * @author Ковальчук Никита Алексеевич
 * @since 2026-09-03
 */
data class CounterState(
    val count: Int = 0,
    val step: Int = 1,
    val maxValue: Int = 100,
    val history: List<Int> = emptyList(),
    val isLoading: Boolean = false
)
