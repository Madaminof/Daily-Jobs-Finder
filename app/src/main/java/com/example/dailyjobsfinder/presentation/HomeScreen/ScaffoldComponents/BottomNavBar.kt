package com.example.dailyjobsfinder.presentation.HomeScreen.ScaffoldComponents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp



sealed class EmployerHomeTab(val route: String, val icon: androidx.compose.ui.graphics.vector.ImageVector, val label: String) {
    object Dashboard : EmployerHomeTab("employer_dashboard", Icons.Default.Home, "Dashboard")
    object Jobs : EmployerHomeTab("employer_jobs", Icons.Default.ListAlt, "E'lonlarim")
    object Candidates : EmployerHomeTab("employer_candidates", Icons.Default.Group, "Nomzodlar")
    object Profile : EmployerHomeTab("employer_profile", Icons.Default.Person, "Profil")
}


@Composable
fun EmployerBottomNavBar(
    selectedTab: EmployerHomeTab,
    onTabSelected: (EmployerHomeTab) -> Unit
) {
    val items = listOf(
        EmployerHomeTab.Dashboard,
        EmployerHomeTab.Jobs,
        EmployerHomeTab.Candidates,
        EmployerHomeTab.Profile
    )

    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceVariant, tonalElevation = 8.dp) {
        items.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.label) },
                label = { Text(screen.label, maxLines = 1) },
                selected = selectedTab == screen,
                onClick = { onTabSelected(screen) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray
                ),
                alwaysShowLabel = false
            )
        }
    }
}