package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class WorkerHomeTab(val route: String, val icon: ImageVector, val label: String,val topBarTitle: String? = null) {
    object Home : WorkerHomeTab("worker_home", Icons.Default.Home, "Bosh Sahifa", topBarTitle = "DayJob.uz")
    object Search : WorkerHomeTab("worker_search", Icons.Default.FavoriteBorder, "Saqlanganlar")
    object Applications : WorkerHomeTab("worker_applications", Icons.Default.Assignment, "Arizalarim")
    object Profile : WorkerHomeTab("worker_profile", Icons.Default.Person, "Profil")
}