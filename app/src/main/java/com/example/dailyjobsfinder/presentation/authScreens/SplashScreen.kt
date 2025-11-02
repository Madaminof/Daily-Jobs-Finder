package com.example.dailyjobsfinder.presentation.authScreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    viewModel: AuthViewModel,
    onNavigate: (String) -> Unit
) {
    val isLoggedIn by viewModel.isUserLoggedIn.collectAsState(initial = false)
    val currentRole by viewModel.currentRole.collectAsState()

    LaunchedEffect(key1 = true) {
        delay(500)

        val nextRoute = when {
            isLoggedIn && currentRole != null -> {
                if (currentRole == "worker") "worker_home" else "employer_home"
            }
            else -> "welcome"
        }
        onNavigate(nextRoute)
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.background)
    }
}