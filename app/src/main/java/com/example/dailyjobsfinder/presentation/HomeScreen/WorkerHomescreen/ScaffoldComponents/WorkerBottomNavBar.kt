package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents


import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WorkerBottomNavBar(
    selectedTab: WorkerHomeTab,
    onTabSelected: (WorkerHomeTab) -> Unit
)   {
    val tabs = listOf(
        WorkerHomeTab.Home,
        WorkerHomeTab.Search,
        WorkerHomeTab.Applications,
        WorkerHomeTab.Profile
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceVariant
    ) {
        tabs.forEach { tab ->
            val isSelected = tab == selectedTab
            NavigationBarItem(
                icon = {
                    Icon(imageVector = tab.icon, contentDescription = tab.label)
                    Spacer(Modifier.height(12.dp))
                },
                label = { Text(
                    tab.label,
                    fontSize = 10.sp
                    ) },
                selected = isSelected,
                onClick = { onTabSelected(tab) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                ),
                alwaysShowLabel = false // <-- har doim matn chiqsin

            )
        }
    }
}