package com.example.dailyjobsfinder.presentation.navGraph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Candidates.CandidatesScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.EmployerHomeScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs.AddJobScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs.JobsListScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.EmployerProfileViewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerHomeScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerViewmodel.WorkerViewmodel
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel
import com.example.dailyjobsfinder.presentation.authScreens.LoginScreen.LoginScreen
import com.example.dailyjobsfinder.presentation.authScreens.RegisterScreens.SignUpScreen
import com.example.dailyjobsfinder.presentation.authScreens.SplashScreen
import com.example.dailyjobsfinder.presentation.authScreens.WelcomeScreen


sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object WorkerHome : Screen("worker_home")
    object EmployerHome : Screen("employer_home")
    object AddPost : Screen("addpost")
    object JoblistScreen : Screen("joblist")
    object EditJob : Screen("edit_job/{jobId}") {
        fun createRoute(jobId: String) = "edit_job/$jobId"
    }
    object Nomzodlar : Screen("nomzodlar")
    object editProfile: Screen("edit")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    jobManagementViewModel: JobManagementViewModel,
    workerViewmodel: WorkerViewmodel,
    profileViewModel: EmployerProfileViewModel
) {

    val startDestination = Screen.Splash.route

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Screen.Splash.route) {
            SplashScreen(
                viewModel = authViewModel,
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStartedClick = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = { role ->
                    val homeRoute = if(role == "worker") Screen.WorkerHome.route else Screen.EmployerHome.route
                    navController.navigate(homeRoute) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToSignUp = { navController.navigate(Screen.SignUp.route) }
            )
        }
        composable(Screen.SignUp.route) {
            SignUpScreen(
                viewModel = authViewModel,
                onSignUpSuccess = { role ->
                    val homeRoute = if(role == "worker") Screen.WorkerHome.route else Screen.EmployerHome.route
                    navController.navigate(homeRoute) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        composable(Screen.WorkerHome.route) {
            WorkerHomeScreen(
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Screen.Splash.route) {
                        popUpTo(0)
                    }
                },
                authViewModel = authViewModel,
                jobViewmodel = jobManagementViewModel,
                workerViewmodel = workerViewmodel,
                navController = navController,
                profileViewModel = profileViewModel
            )
        }
        composable(Screen.EmployerHome.route) {
            EmployerHomeScreen(
                viewModel = authViewModel,
                jobViewmodel = jobManagementViewModel,
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Screen.Splash.route) {
                        popUpTo(0)
                    }
                },
                navController,
            )
        }

        composable(Screen.JoblistScreen.route) {
            JobsListScreen(
                onEditJobClick = { jobId ->
                    navController.navigate(Screen.EditJob.createRoute(jobId))
                },
            )
        }
        composable(Screen.AddPost.route) {
            AddJobScreen(
                navController = navController
            )
        }

        composable(Screen.Nomzodlar.route) {
            CandidatesScreen()
        }



    }
}