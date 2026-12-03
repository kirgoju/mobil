package com.example.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.navigation.navigation.NavGraph

/** Запускает приложение в теме Material 3. */
class MainActivity : ComponentActivity() {
    /** Создаёт композицию при запуске Activity. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { NavGraph() } }
    }
}
