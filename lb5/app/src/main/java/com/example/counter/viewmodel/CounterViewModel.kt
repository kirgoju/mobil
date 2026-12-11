package com.example.counter.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.counter.data.CounterState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Управляет значением, шагом и историей счётчика. */
class CounterViewModel(private val savedState: SavedStateHandle) : ViewModel() {
    private val savedCount = savedState.get<Int>("count")
    private val _state = MutableStateFlow(
        CounterState(
            count = savedCount ?: 0,
            step = savedState["step"] ?: 1,
            history = savedState.get<IntArray>("history")?.toList().orEmpty(),
            isLoading = savedCount == null
        )
    )
    val state: StateFlow<CounterState> = _state.asStateFlow()

    init {
        if (savedCount == null) loadInitialValue()
    }

    /** Имитирует загрузку начального значения при первом запуске. */
    private fun loadInitialValue() {
        viewModelScope.launch {
            delay(1_000)
            updateState { it.copy(count = 42, isLoading = false) }
        }
    }

    /** Увеличивает значение на текущий шаг. */
    fun increment() = changeCount(1)

    /** Уменьшает значение на текущий шаг. */
    fun decrement() = changeCount(-1)

    /** Возвращает счётчик к нулю и очищает историю. */
    fun reset() = updateState { it.copy(count = 0, history = emptyList()) }

    /** Устанавливает один из предусмотренных шагов. */
    fun setStep(step: Int) = updateState { it.copy(step = step) }

    /** Ограничивает значение диапазоном 0–100 и запоминает последнее изменение. */
    private fun changeCount(direction: Int) = updateState { current ->
        val count = (current.count + direction * current.step).coerceIn(0, current.maxValue)
        if (count == current.count) current
        else current.copy(count = count, history = (listOf(count) + current.history).take(10))
    }

    /** Публикует состояние и сохраняет его для восстановления процесса. */
    private fun updateState(transform: (CounterState) -> CounterState) {
        _state.update(transform)
        val current = _state.value
        savedState["count"] = current.count
        savedState["step"] = current.step
        savedState["history"] = current.history.toIntArray()
    }
}
