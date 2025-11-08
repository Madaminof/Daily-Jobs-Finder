package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerSearch

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerDashboard.JobCard
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel

@Composable
fun WorkerSearchScreen(
    jobViewmodel: JobManagementViewModel,
    navController: NavController
) {
    val state by jobViewmodel.state.collectAsState()
    var searchQuery by remember { mutableStateOf("") }


    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "Search",
            fontWeight = FontWeight.Bold
        )


    }
}