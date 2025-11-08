package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerDashboard.TabRowDashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dailyjobsfinder.domain.InternetService.ConnectivityObserver
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.EmployerProfileViewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents.WorkerHomeTab
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerDashboard.CustomLinearProgressIndicator
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerDashboard.JobCard
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerViewmodel.WorkerViewmodel


@Composable
fun TabRowResultAllJob(
    onSelectTab: (WorkerHomeTab) -> Unit,
    workerViewModel: WorkerViewmodel = hiltViewModel(),
    profileViewModel: EmployerProfileViewModel

){
    val state by workerViewModel.state.collectAsState()
    val connectivityStatus by workerViewModel.isOnline.collectAsState()
    val isConnected = connectivityStatus == ConnectivityObserver.Status.Available

    LaunchedEffect(isConnected, state.jobsList.isEmpty()) {
        if (isConnected && state.jobsList.isEmpty()) {
            workerViewModel.loadAllJobs()
        }
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CustomLinearProgressIndicator()
        }
    }
    // 2. HOLAT: Internet yo'q VA ro'yxat BO'SH
    else if (!isConnected && state.jobsList.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Internetga ulanish mavjud emas.",
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { workerViewModel.loadAllJobs() }) {
                    Text("Qayta urinish")
                }
            }
        }
    }
    // 3. HOLAT: Ro'yxat Bo'sh (va internet bor, ammo yuklash tugagan)
    else if (state.jobsList.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Hozirda mavjud ish postlari yo'q.")
        }
    }
    // 4. HOLAT: Muvaffaqiyatli (Royxat to'la, internet bo'lishi shart emas)
    else {
        Spacer(Modifier.height(4.dp))
        LazyColumn(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            items(
                items = state.jobsList.sortedByDescending { it.postedAtSortTime },
                key = { job -> job.id }
            ) { job ->
                val animationState = remember {
                    MutableTransitionState(false).apply {
                        targetState = true
                    }
                }
                AnimatedVisibility(
                    visibleState = animationState,
                    enter = slideInVertically(
                        initialOffsetY = { fullHeight -> fullHeight / 2 }
                    ) + fadeIn(
                        animationSpec = tween(durationMillis = 500)
                    ),
                    exit = fadeOut(animationSpec = tween(durationMillis = 200))
                ) {
                    JobCard(
                        job = job,
                        onApplyClick = {onSelectTab(WorkerHomeTab.Applications)},
                        profileViewModel = profileViewModel

                    )
                }
            }
        }
    }
}


@Composable
fun TabRowResultDayOrFullTimeJobs(
    onSelectTab: (WorkerHomeTab) -> Unit,
    workerViewModel: WorkerViewmodel = hiltViewModel(),
    jobType:String,
    profileViewModel: EmployerProfileViewModel
){
    val state by workerViewModel.state.collectAsState()
    val connectivityStatus by workerViewModel.isOnline.collectAsState()

    val isConnected = connectivityStatus == ConnectivityObserver.Status.Available

    LaunchedEffect(isConnected, state.jobsList.isEmpty()) {
        if (isConnected && state.jobsList.isEmpty()) {
            workerViewModel.loadAllJobs()
        }
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CustomLinearProgressIndicator()
        }
    }
    // 2. HOLAT: Internet yo'q VA ro'yxat BO'SH
    else if (!isConnected && state.jobsList.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Internetga ulanish mavjud emas",
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { workerViewModel.loadAllJobs() }) {
                    Text("Qayta urinish")
                }
            }
        }
    }
    // 3. HOLAT: Ro'yxat Bo'sh (va internet bor, ammo yuklash tugagan)
    else if (state.jobsList.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Hozirda mavjud ish postlari yo'q.")
        }
    }
    // 4. HOLAT: Muvaffaqiyatli (Royxat to'la, internet bo'lishi shart emas)
    else {
        Spacer(Modifier.height(4.dp))
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            items(
                items = state.jobsList.sortedByDescending { it.postedAtSortTime },
                key = { it.id }
            ) { job ->
                if (job.jobType == jobType){
                    val animationState = remember {
                        MutableTransitionState(false).apply {
                            targetState = true
                        }
                    }
                    AnimatedVisibility(
                        visibleState = animationState,
                        enter = slideInVertically(
                            initialOffsetY = { fullHeight -> fullHeight / 2 }
                        ) + fadeIn(
                            animationSpec = tween(durationMillis = 500)
                        ),
                        exit = fadeOut(animationSpec = tween(durationMillis = 200))
                    ) {
                        JobCard(
                            job = job,
                            onApplyClick = {onSelectTab(WorkerHomeTab.Applications)},
                            profileViewModel = profileViewModel
                        )
                    }
                }
            }
        }
    }
}