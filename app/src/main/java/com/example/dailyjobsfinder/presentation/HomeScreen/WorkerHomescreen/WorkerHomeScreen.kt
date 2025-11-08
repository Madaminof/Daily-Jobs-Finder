package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerViewmodel.WorkerViewmodel
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.navigation.NavController
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents.WorkerBottomNavBar
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents.WorkerHomeTab
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerArizalarim.WorkerApplicationsScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerDashboard.WorkerDashboard
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerProfile.WorkerProfileScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerSearch.WorkerSearchScreen
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import com.example.dailyjobsfinder.R
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.EmployerProfileViewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents.WorkerHomeCenterTopBar

@Composable
fun WorkerHomeScreen(
    authViewModel: AuthViewModel,
    jobViewmodel: JobManagementViewModel,
    workerViewmodel: WorkerViewmodel,
    onLogout: () -> Unit,
    navController: NavController,
    profileViewModel: EmployerProfileViewModel
) {
    var selectedTab: WorkerHomeTab by remember { mutableStateOf(WorkerHomeTab.Home) }
    val onSelectTab: (WorkerHomeTab) -> Unit = { tab -> selectedTab = tab }

    BackHandler(enabled = selectedTab != WorkerHomeTab.Home) {
        selectedTab = WorkerHomeTab.Home
    }

    val profileImageId: Int? = if (selectedTab == WorkerHomeTab.Home) {
        R.drawable.icon
    } else {
        null
    }

    Scaffold(
        topBar = {
            val result:String
            if (selectedTab.topBarTitle == null){
                result = selectedTab.label
            }else{
                result = selectedTab.topBarTitle.toString()
            }

            WorkerHomeCenterTopBar(
                title = result,
                profileImageResId = profileImageId,
                onProfileClick = {
                    onSelectTab(WorkerHomeTab.Profile)
                },
                onNotificationClick = {  },
            )
        },
        bottomBar = {
            WorkerBottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = onSelectTab
            )
        },
        content = { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
                when (selectedTab) {
                    is WorkerHomeTab.Home -> WorkerDashboard(
                        workerViewModel = workerViewmodel,
                        onSelectTab = onSelectTab,
                        profileViewModel = profileViewModel
                    )
                    is WorkerHomeTab.Search -> WorkerSearchScreen(
                        jobViewmodel = jobViewmodel,
                        navController = navController
                    )
                    is WorkerHomeTab.Applications -> WorkerApplicationsScreen(
                        navController = navController
                    )
                    is WorkerHomeTab.Profile -> WorkerProfileScreen(
                        authViewModel = authViewModel,
                        onLogout = onLogout
                    )
                }
            }
        }
    )
}