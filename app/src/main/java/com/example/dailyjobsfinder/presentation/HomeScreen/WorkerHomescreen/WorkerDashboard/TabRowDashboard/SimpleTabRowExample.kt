package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerDashboard.TabRowDashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile.EmployerProfileViewModel
import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.ScaffoldComponents.WorkerHomeTab

@Composable
fun SimpleTabRowExample(
    onSelectTab: (WorkerHomeTab) -> Unit,
    profileViewModel: EmployerProfileViewModel
) {
    val tabTitles = listOf("All Jobs", "Day Job", "Full time")
    var selectedTabIndex by remember { mutableStateOf(0) }

    Column {
        TabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            indicator = { tabPositions ->
                TabRowDefaults.Indicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex])
                        .padding(horizontal = 24.dp),
                    color = MaterialTheme.colorScheme.background,
                    height = 5.dp,
                )
            }
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    onClick = {
                        selectedTabIndex = index
                    },
                    selected = selectedTabIndex == index,
                    text = {
                        Text(
                            text = title,
                            fontFamily = FontFamily.SansSerif,
                            fontStyle = FontStyle.Italic,
                            fontSize = 12.sp
                            )
                           },

                    )
            }
        }
        TabContent(index = selectedTabIndex, onSelectTab = onSelectTab, profileViewModel = profileViewModel)
    }
}


@Composable
fun TabContent(
    index: Int,
    onSelectTab: (WorkerHomeTab) -> Unit,
    profileViewModel: EmployerProfileViewModel
) {
    when (index) {
        0 -> {
            TabRowResultAllJob(onSelectTab = onSelectTab, profileViewModel = profileViewModel)
        }
        1 -> {
            TabRowResultDayOrFullTimeJobs(onSelectTab, jobType = "day job", profileViewModel = profileViewModel)
        }
        2 -> {
            TabRowResultDayOrFullTimeJobs(onSelectTab, jobType = "full time", profileViewModel = profileViewModel)
        }
        else -> {
        }
    }
}