package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Dashboard

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun EmployerDashboard(onPostJobClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Ish beruvchi Boshqaruv Paneli", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onPostJobClick) {
            Text("Yangi ish e'loni joylash")
        }
        // Ma'lumotlar kartalari (Masalan: Aktiv e'lonlar, Arizalar soni) bu yerga qo'shiladi
    }
}