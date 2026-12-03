package com.example.navigation.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.navigation.components.UserCard
import com.example.navigation.data.getSampleUsers

/** Показывает список и передаёт идентификатор выбранного пользователя. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(onSelect: (Int) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Список пользователей") }) }) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            items(getSampleUsers(), key = { it.id }) { user ->
                UserCard(user, onClick = { onSelect(user.id) })
            }
        }
    }
}

/** Предпросмотр списка пользователей. */
@Preview(showBackground = true)
@Composable
private fun UserListPreview() {
    MaterialTheme { UserListScreen {} }
}
