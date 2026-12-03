package com.example.navigation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigation.data.getSampleUsers

/** Ищет профиль по идентификатору и показывает его сведения. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreen(userId: Int, onBack: () -> Unit) {
    val user = getSampleUsers().find { it.id == userId }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Профиль пользователя") }, navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
            }
        })
    }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (user == null) {
                Text("Пользователь не найден")
            } else {
                Text(user.name, style = MaterialTheme.typography.headlineMedium)
                Text("Возраст: ${user.age}")
                Text("Город: ${user.city}")
                Text("Email: ${user.email}")
            }
        }
    }
}

/** Предпросмотр первого профиля. */
@Preview(showBackground = true)
@Composable
private fun UserDetailPreview() {
    MaterialTheme { UserDetailScreen(getSampleUsers().first().id) {} }
}
