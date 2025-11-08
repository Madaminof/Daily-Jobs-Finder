package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen

import androidx.activity.compose.BackHandler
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
import androidx.navigation.NavController
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.ScaffoldComponents.EmployerBottomNavBar
import com.example.dailyjobsfinder.presentation.HomeScreen.ScaffoldComponents.EmployerHomeTab
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Candidates.CandidatesScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Dashboard.EmployerDashboard
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs.JobsListScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.EmployerProfileScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents.WorkerHomeCenterTopBar
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import com.example.dailyjobsfinder.presentation.navGraph.Screen

@Composable
fun EmployerHomeScreen(
    viewModel: AuthViewModel,
    jobViewmodel: JobManagementViewModel,
    onLogout: () -> Unit,
    navController: NavController,
) {
    var selectedTab: EmployerHomeTab by remember { mutableStateOf(EmployerHomeTab.Dashboard) }
    val onSelectTab: (EmployerHomeTab) -> Unit = { tab -> selectedTab = tab }
    val navigateToRoute: (String) -> Unit = { route ->
        navController.navigate(route)
    }

    BackHandler(enabled = selectedTab != EmployerHomeTab.Dashboard) {
        selectedTab = EmployerHomeTab.Dashboard
    }
    Scaffold(
        topBar = {
            when(selectedTab){
                is EmployerHomeTab.Dashboard -> WorkerHomeCenterTopBar(
                    title = "Dashboard",
                    profileImageResId = null,
                    onProfileClick = {},
                    onNotificationClick = {},
                )
                is EmployerHomeTab.Jobs ->
                    WorkerHomeCenterTopBar(
                        title = "E'lonlarim",
                        profileImageResId = null,
                        onProfileClick = {},
                        onNotificationClick = {},
                    )
                is EmployerHomeTab.Profile ->
                    WorkerHomeCenterTopBar(
                        title = "Profil",
                        profileImageResId = null,
                        onProfileClick = {},
                        onNotificationClick = {},
                    )
                is EmployerHomeTab.Candidates ->
                    WorkerHomeCenterTopBar(
                        title = "Yozishmalar",
                        profileImageResId = null,
                        onProfileClick = {},
                        onNotificationClick = {},
                    )
            }
        },
        bottomBar = {
            EmployerBottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = onSelectTab
            )
        },
        content = { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
                when (selectedTab) {
                    is EmployerHomeTab.Dashboard -> EmployerDashboard(
                        onProfileClick = { onSelectTab(EmployerHomeTab.Profile) },
                        onNavigateToRoute = navigateToRoute,
                        viewModel = jobViewmodel,
                        authViewModel = viewModel,
                        onSelectTab = onSelectTab
                    )
                    is EmployerHomeTab.Jobs -> JobsListScreen(onEditJobClick = { jobId ->
                        navController.navigate("edit_job/$jobId")
                    },)
                    is EmployerHomeTab.Candidates -> CandidatesScreen()
                    is EmployerHomeTab.Profile ->
                        EmployerProfileScreen(
                            onLogout = onLogout,
                            navController = navController,
                        )
                }
            }
        },
        floatingActionButton = {
            if (selectedTab == EmployerHomeTab.Dashboard || selectedTab == EmployerHomeTab.Jobs) {
                FloatingActionButton(
                    onClick = { navController.navigate(Screen.AddPost.route)},
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Ish joyi e'lon qilish", tint = Color.White)
                }
            }
        }
    )
}