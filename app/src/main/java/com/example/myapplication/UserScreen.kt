package com.example.myapplication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun UserScreen(modifier: Modifier = Modifier) {

    var users by remember { mutableStateOf<List<User>>(emptyList()) }
    var error by remember { mutableStateOf<String?>(null) }

    val api = NetworkModule.api

    LaunchedEffect(Unit) {
        try {
            val response = withContext(Dispatchers.IO) {
                api.getUsers()
            }

            if (response.isSuccessful) {
                users = response.body() ?: emptyList()
            } else {
                error = "Error: ${response.code()}"
            }

        } catch (e: Exception) {
            error = e.message
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            error != null -> {
                Text("❌ $error", color = Color.Red)
            }

            users.isEmpty() -> {
                Text("Loading...", color = Color.White)
            }

            else -> {
                UserList(users)
            }
        }
    }
}