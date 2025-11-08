package com.example.dailyjobsfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.EmployerProfileViewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerViewmodel.WorkerViewmodel
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel
import com.example.dailyjobsfinder.presentation.navGraph.NavGraph
import com.example.dailyjobsfinder.ui.theme.DailyJobsFinderTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val PrimaryGreen = Color(0xFF1699AC)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        window.statusBarColor = PrimaryGreen.toArgb()

        setContent {
            DailyJobsFinderTheme{

                val systemUiController = rememberSystemUiController()
                SideEffect {
                    systemUiController.setStatusBarColor(
                        color = PrimaryGreen,
                        darkIcons = false
                    )
                }

                val navController = rememberNavController()
                val authviewModel: AuthViewModel = hiltViewModel()
                val jobViewmodel: JobManagementViewModel = hiltViewModel()
                val workerviewmodel: WorkerViewmodel = hiltViewModel()
                val profileViewModel: EmployerProfileViewModel = hiltViewModel()








                NavGraph(
                    navController,
                    authViewModel = authviewModel,
                    jobManagementViewModel = jobViewmodel,
                    workerViewmodel = workerviewmodel,
                    profileViewModel = profileViewModel
                )
            }
        }
    }
}
