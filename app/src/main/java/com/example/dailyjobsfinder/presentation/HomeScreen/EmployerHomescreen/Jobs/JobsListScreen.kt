package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Jobs.Dialogs.EditJobDialog
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.Utils.toJobPostSortTime
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun JobsListScreen(
    viewModel: JobManagementViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel(),
    onEditJobClick: (String) -> Unit,
    ) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    val employerId = authViewModel.currentUser?.uid ?: "test_employer_id"

    LaunchedEffect(Unit) {
        viewModel.loadEmployerJobs(employerId)
    }
    LaunchedEffect(state.errorMessage, state.successMessage) {
        state.errorMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            viewModel.clearMessages()
        }
        state.successMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.clearMessages()
        }
    }
    Scaffold { paddingValues ->
        val animationState = remember {
            MutableTransitionState(false).apply {
                targetState = true
            }
        }
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                when {
                    state.isLoading && state.jobsList.isEmpty() -> LoadingIndicator()
                    state.errorMessage != null -> ErrorMessage(state.errorMessage!!)
                    state.jobsList.isEmpty() -> EmptyListMessage()
                    else ->
                        AnimatedVisibility(
                            visibleState = animationState,
                            enter = slideInVertically(
                                initialOffsetY = { fullHeight -> fullHeight / 2 }
                            ) + fadeIn(
                                animationSpec = tween(durationMillis = 1000)
                            ),
                            exit = fadeOut(animationSpec = tween(durationMillis = 500))
                        ){
                            JobItemsList(
                                jobs = state.jobsList,
                                viewModel = viewModel,
                                onEditClick = onEditJobClick,
                                onDeleteClick = { jobId -> viewModel.deleteJob(jobId, employerId) }
                            )
                        }

                }
            }
        }

    }


@Composable
fun JobItemsList(
    jobs: List<Job>,
    viewModel: JobManagementViewModel,
    onEditClick: (String) -> Unit,
    onDeleteClick: (String) -> Unit
) {
    val deletingJobId = viewModel.deletingJobId

    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(jobs, key = { it.id }) { job ->
                JobItemCard(
                    job = job,
                    isDeleting = deletingJobId == job.id,
                    onDeleteClick = { onDeleteClick(job.id) }
                )

        }
    }
}

@Composable
fun JobItemCard(
    job: Job,
    isDeleting: Boolean,
    onDeleteClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { expanded = !expanded }
            .animateContentSize(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.onSecondaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Title
            Text(
                text = job.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.secondaryContainer
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${job.price} | ${job.location}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))

            job.description?.let { desc ->
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (expanded) {
                Divider()
                Spacer(modifier = Modifier.height(8.dp))

                // Qo‘shimcha ma'lumotlar
                Text(
                    text = "Kerakli ishchilar: ${job.workersCount} ta",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "tel: ${job.connection} ",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Ish vaqti: ${job.date}", // masalan: "8:00 – 17:00"
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                JobPostTime(job.postedAt)


                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    if (isDeleting) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        IconButton(onClick = {showEditDialog = true}) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Tahrirlash",
                                tint = MaterialTheme.colorScheme.onTertiary
                            )
                        }
                        IconButton(onClick = onDeleteClick) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "O'chirish",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
            if (showEditDialog) {
                EditJobDialog(
                    job = job,
                    onDismiss = { showEditDialog = false },
                    viewModel = viewModel()
                )
            }
        }
    }
}

@Composable
fun JobPostTime(jobPostedAtString: String) {
    val timeInMillis = remember(jobPostedAtString) {
        jobPostedAtString.toJobPostSortTime()
    }
    if (timeInMillis == 0L) {
        Text(text = "Vaqt noma'lum", style = MaterialTheme.typography.bodySmall)
        return
    }
    val jobPostedAt = remember(timeInMillis) { Date(timeInMillis) }

    val now = Calendar.getInstance()
    val postCalendar = Calendar.getInstance().apply { time = jobPostedAt }

    val displayText = remember(jobPostedAt) {
        if (now.get(Calendar.YEAR) == postCalendar.get(Calendar.YEAR) &&
            now.get(Calendar.DAY_OF_YEAR) == postCalendar.get(Calendar.DAY_OF_YEAR)
        ) {
            SimpleDateFormat("HH:mm", Locale.getDefault()).format(jobPostedAt)
        } else {
            SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(jobPostedAt)
        }
    }

    Text(
        text = "Yaratilgan post vaqti: $displayText",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}

@Composable
fun LoadingIndicator() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorMessage(message: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Info, contentDescription = "Error", tint = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
            Text("Xatolik: $message", color = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
fun EmptyListMessage() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            "Siz hali hech qanday ish e'loni joylamadingiz.\n'+' tugmasi orqali yangi e'lon bering.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Medium
        )
    }
}
