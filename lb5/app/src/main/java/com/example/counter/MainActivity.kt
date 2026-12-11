package com.example.counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.counter.ui.CounterScreen

/** Запускает приложение в теме Material 3. */
class MainActivity : ComponentActivity() {
    /** Создаёт композицию при запуске Activity. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { CounterScreen() } }
    }
}
