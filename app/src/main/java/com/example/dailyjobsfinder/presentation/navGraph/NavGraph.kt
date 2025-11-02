package com.example.dailyjobsfinder.presentation.navGraph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.EmployerHomeScreen
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerHomeScreen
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
}

@Composable
fun NavGraph(navController: NavHostController, viewModel: AuthViewModel) {

    val startDestination = Screen.Splash.route

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Screen.Splash.route) {
            SplashScreen(
                viewModel = viewModel,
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
                viewModel = viewModel,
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
                viewModel = viewModel,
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
                viewModel = viewModel,
                onLogout = {
                    viewModel.logout()
                    navController.navigate(Screen.Splash.route) {
                        popUpTo(0)
                    }
                }
            )
        }
        composable(Screen.EmployerHome.route) {
            EmployerHomeScreen(
                viewModel = viewModel,
                onLogout = {
                    viewModel.logout()
                    navController.navigate(Screen.Splash.route) {
                        popUpTo(0)
                    }
                }
            )
        }
    }
}