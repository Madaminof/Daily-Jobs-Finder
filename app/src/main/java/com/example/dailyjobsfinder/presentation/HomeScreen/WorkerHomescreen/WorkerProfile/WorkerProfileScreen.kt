package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerProfile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel // Auth ViewModel importi

@Composable
fun WorkerProfileScreen(
    authViewModel: AuthViewModel,
    onLogout: () -> Unit
) {
    val user = authViewModel.currentUser // Joriy foydalanuvchi ma'lumotini olish

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()), // Profil uzun bo'lsa scroll qilish
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(32.dp))

        // 1. Profil Sarlavhasi
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Mening Profilim",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            // Tahrirlash tugmasi
            IconButton(onClick = { /* Profilni tahrirlash ekraniga o'tish */ }) {
                Icon(Icons.Default.Edit, contentDescription = "Profilni tahrirlash")
            }
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        // 2. Foydalanuvchi Ma'lumotlari
        Text(text = "Email: ${user?.email ?: "Noma'lum"}", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Ism: [Ism kiritilmagan]", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(32.dp))

        // 3. Sozlamalar va Qo'shimcha Amallar (Misol)

        // 4. Chiqish Tugmasi
        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Tizimdan Chiqish", color = MaterialTheme.colorScheme.onError)
        }
    }
}