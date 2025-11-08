package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.dailyjobsfinder.R
import com.example.dailyjobsfinder.presentation.HomeScreen.ScaffoldComponents.EmployerHomeTab
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementViewModel
import com.example.dailyjobsfinder.presentation.authScreens.AuthViewmodel.AuthViewModel

val PrimaryColor = Color(0xFF007AFF)
val SuccessColor = Color(0xFF34C759)
val WarningColor = Color(0xFFFF9500)
val DangerColor = Color(0xFFFF3B30)

data class StatCard(
    val title: String,
    val value: String,
    val description: String,
    val icon: ImageVector,
    val color: Color,
    val action: () -> Unit,
    val isLoading: Boolean = false,
)

data class UpcomingJob(
    val id: String,
    val title: String,
    val date: String,
    val workerCount: String,
    val isFull: Boolean
)

@Composable
fun EmployerDashboard(
    onProfileClick: () -> Unit,
    viewModel: JobManagementViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel(),
    onNavigateToRoute: (String) -> Unit,
    onSelectTab: (EmployerHomeTab) -> Unit,
    ){
    val state by viewModel.state.collectAsState()
    val count = state.jobsList.count()
    val employerId = authViewModel.currentUser?.uid ?: "test_employer_id"

    LaunchedEffect(key1 = true) {
        viewModel.loadEmployerJobs(employerId = employerId)
    }
    val stats = listOf(
        StatCard(
            title = "Yangi Arizalar",
            value = "0",
            description = "Ko'rib chiqishga shoshiling!",
            icon = Icons.Default.Inbox,
            color = WarningColor,
            action = {onSelectTab(EmployerHomeTab.Candidates)},
            isLoading = state.isLoading
        ),
        StatCard(
            title = "Ish E'lonlarim",
            value = "$count",
            description = "Jarayonni nazorat qilish.",
            icon = Icons.Default.Work,
            color = PrimaryColor,
            action =  {onSelectTab(EmployerHomeTab.Jobs)},
            isLoading = state.isLoading
        ),
        StatCard(
            title = "Baholash Talabi",
            value = "0",
            description = "Fikr bildirish.",
            icon = Icons.Default.Star,
            color = DangerColor,
            action = {  },
            isLoading = state.isLoading
        ),
        StatCard(
            title = "O'rtacha Reyting",
            value = "0.0",
            description = "Ishonchlilik ko'rsatkichi.",
            icon = Icons.Default.EmojiEvents,
            color = SuccessColor,
            action = onProfileClick,
            isLoading = state.isLoading
        )
    )
    val upcomingJobs = listOf(
        UpcomingJob("j1", "Omborni Yig'ishtirish", "Ertaga, 03.11", "2 nafar ishchi", true),
        UpcomingJob("j2", "Reklama Tarqatish", "05.11", "3 nafar ishchi", false),
        UpcomingJob("j3", "Qurilishda yordam", "10.11", "5 nafar ishchi", true),
        UpcomingJob("j4", "Bog'dorchilik", "12.11", "1 nafar ishchi", false)
    )
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Spacer(Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 8.dp)
            ) {
                Text(
                    text = "Vaziyatga Bir Nazar",
                    fontSize = 18.sp, // Kattaroq matn
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.secondaryContainer
                )
                Text(
                    text = "Show All",
                    fontSize = 12.sp, // Kichikroq matn
                    fontWeight = FontWeight.Light,
                    color = MaterialTheme.colorScheme.secondaryContainer
                )
            }

        }
        item {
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
                    animationSpec = tween(durationMillis = 2000)
                ),
                exit = fadeOut(animationSpec = tween(durationMillis = 500))
            ){
                StatCardsRow(stats = stats)
            }
        }
        item {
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
                    animationSpec = tween(durationMillis = 1000)
                ),
                exit = fadeOut(animationSpec = tween(durationMillis = 500))
            ){
                PriorityActionCard(onReviewApplicantsClick = { onSelectTab(EmployerHomeTab.Candidates) })
            }
        }
        item {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 8.dp, top = 8.dp)

            ){
                Text(
                    text = "Kelgusi Loyihalar",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onTertiary,
                )
                Text(
                    text = "Show All",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Light,
                    color = MaterialTheme.colorScheme.onTertiary,
                )

            }

        }
        items(upcomingJobs) { job ->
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
                    animationSpec = tween(durationMillis = 1000)
                ),
                exit = fadeOut(animationSpec = tween(durationMillis = 500))
            ){
                UpcomingJobItem(job = job, onClick = { onSelectTab(EmployerHomeTab.Jobs) })
            }
        }

        item {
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
                    animationSpec = tween(durationMillis = 1000)
                ),
                exit = fadeOut(animationSpec = tween(durationMillis = 500))
            ){
                AppInfoBanner()
            }
        }
    }
}

@Composable
fun StatCardsRow(stats: List<StatCard>) {
    val cardShape = RoundedCornerShape(20.dp)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        items(stats) { stat ->
            Card(
                modifier = Modifier
                    .width(170.dp)
                    .clip(cardShape)
                    .clickable(
                        onClick = stat.action,
                        indication = rememberRipple(color = stat.color.copy(alpha = 0.2f)),
                        interactionSource = remember { MutableInteractionSource() }
                    ),
                shape = cardShape,
                colors = CardDefaults.cardColors(containerColor = stat.color.copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Icon(
                        imageVector = stat.icon,
                        contentDescription = stat.title,
                        tint = stat.color,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    if (stat.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(28.dp),
                            color = stat.color,
                            strokeWidth = 3.dp
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                    } else {
                        Text(
                            text = stat.value,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.secondaryContainer
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                    }
                    Text(
                        text = stat.title,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onTertiary.copy(0.7f)
                    )
                }
            }
        }
    }
}

@Composable
fun PriorityActionCard(onReviewApplicantsClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WarningColor.copy(0.1f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.NotificationsActive,
                    contentDescription = "Alert",
                    tint = WarningColor,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ustuvor vazifa",
                    fontWeight = FontWeight.Bold,
                    color = WarningColor
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Qurilishda yordamchi kerak",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.secondaryContainer.copy(0.7f)
            )
            Text(
                text = "8 ta yangi ariza kutmoqda",
                color = MaterialTheme.colorScheme.secondaryContainer.copy(0.5f),
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Button(
                onClick = onReviewApplicantsClick,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WarningColor)
            ) {
                Text("Arizalarni ko'rib chiqish", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun UpcomingJobItem(job: UpcomingJob, onClick: () -> Unit) {
    val cardShape = RoundedCornerShape(16.dp)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(cardShape)
            .clickable(
                onClick = onClick,
                indication = rememberRipple(color = MaterialTheme.colorScheme.surfaceTint),
                interactionSource = remember { MutableInteractionSource() }
            ),
        shape = cardShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.onSecondaryContainer)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = job.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.secondaryContainer
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = job.date,
                    color = PrimaryColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = job.workerCount,
                    color = if (job.isFull) SuccessColor else DangerColor,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp
                )
                Box(
                    modifier = Modifier
                        .background(
                            color = if (job.isFull) SuccessColor.copy(alpha = 0.1f) else DangerColor.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = if (job.isFull) "To'la" else "Ochiq",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (job.isFull) SuccessColor else DangerColor
                    )
                }
            }

            Spacer(Modifier.width(12.dp))
            Icon(Icons.Default.ArrowForwardIos, contentDescription = "Detallar", modifier = Modifier.size(16.dp), tint = Color.Gray)
        }
    }
}

@Composable
fun AppInfoBanner() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceTint.copy(0.2f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.icon),
                contentDescription = "Ilova Haqida",
                tint = Color.Unspecified,
                modifier = Modifier.size(36.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = "Daily Jobs - Tezkor va Ishonchli",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Ishchilar va ish beruvchilar uchun kunlik ishlarni tezkor topish platformasi.", // 👈 Maqsad yangilandi
                    color =MaterialTheme.colorScheme.secondaryContainer.copy(0.5f),
                    fontSize = 12.sp
                )
            }
        }
    }
}