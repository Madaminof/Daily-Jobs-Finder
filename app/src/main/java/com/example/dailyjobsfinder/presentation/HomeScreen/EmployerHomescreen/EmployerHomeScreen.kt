package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel

// Importlar to'g'rilandi:
import com.example.dailyjobsfinder.presentation.HomeScreen.ScaffoldComponents.EmployerBottomNavBar
import com.example.dailyjobsfinder.presentation.HomeScreen.ScaffoldComponents.EmployerHomeTab
import com.example.dailyjobsfinder.presentation.HomeScreen.ScaffoldComponents.EmployerHomeTopBar
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Candidates.CandidatesScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Dashboard.EmployerDashboard
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs.JobsListScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.EmployerProfileScreen


@Composable
fun EmployerHomeScreen(
    viewModel: AuthViewModel,
    onLogout: () -> Unit
) {
    // Navigatsiya holatini saqlash
    var selectedTab: EmployerHomeTab by remember { mutableStateOf(EmployerHomeTab.Dashboard) }

    Scaffold(
        topBar = { EmployerHomeTopBar() },
        bottomBar = {
            EmployerBottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        },
        // Asosiy kontent
        content = { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
                // Tanlangan bo'limni ko'rsatish
                // ✨ BU YERDA TUR MOS KELISHI KAFOLATLANADI:
                when (selectedTab) {
                    is EmployerHomeTab.Dashboard -> EmployerDashboard(onPostJobClick = {  })
                    is EmployerHomeTab.Jobs -> JobsListScreen()
                    is EmployerHomeTab.Candidates -> CandidatesScreen()
                    is EmployerHomeTab.Profile -> EmployerProfileScreen(onLogout = onLogout)
                }
            }
        },
        // Ish Joyi E'lon Qilish uchun asosiy tugma
        floatingActionButton = {
            // ✨ BU YERDA HAM TUR MOS KELISHI KAFOLATLANADI:
            if (selectedTab == EmployerHomeTab.Dashboard || selectedTab == EmployerHomeTab.Jobs) {
                FloatingActionButton(
                    onClick = { /* Job Post ekraniga o'tish */ },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Ish joyi e'lon qilish", tint = Color.White)
                }
            }
        }
    )
}