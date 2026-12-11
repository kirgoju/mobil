package com.example.counter.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.counter.viewmodel.CounterViewModel

/** Подписывает интерфейс счётчика на состояние ViewModel. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(model: CounterViewModel = viewModel()) {
    val state by model.state.collectAsState()
    Scaffold(topBar = { TopAppBar(title = { Text("Счётчик") }) }) { padding ->
        Column(
            Modifier.fillMaxWidth().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator()
            } else {
                AnimatedContent(state.count, label = "Значение счётчика") { count ->
                    Text(count.toString(), style = MaterialTheme.typography.displayLarge)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = model::decrement, enabled = !state.isLoading && state.count > 0) {
                    Text("−")
                }
                Button(
                    onClick = model::increment,
                    enabled = !state.isLoading && state.count < state.maxValue
                ) {
                    Text("+")
                }
            }
            Text("Шаг счёта")
            Row(Modifier.selectableGroup()) {
                for (step in listOf(1, 5, 10, 25)) {
                    Row(
                        modifier = Modifier
                            .selectable(
                                selected = state.step == step,
                                enabled = !state.isLoading,
                                role = Role.RadioButton,
                                onClick = { model.setStep(step) }
                            )
                            .heightIn(min = 48.dp)
                            .padding(horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        RadioButton(selected = state.step == step, onClick = null, enabled = !state.isLoading)
                        Text(step.toString())
                    }
                }
            }
            OutlinedButton(onClick = model::reset, enabled = !state.isLoading) { Text("Сброс") }
            if (state.history.isNotEmpty()) {
                Text("История: " + state.history.joinToString())
            }
        }
    }
}
