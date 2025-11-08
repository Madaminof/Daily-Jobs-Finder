package com.example.dailyjobsfinder.domain.model

import com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.Utils.toJobPostSortTime

data class Job(
    val id: String = "",
    val employerId: String,
    val title: String,
    val price: String,
    val location: String,
    val date: String,
    val workersCount: Int,
    val description: String? = null,
    val postedAt: String = "",
    val connection: String,
    val jobType: String = "Vaqtincha", // hard coded
){
    val postedAtSortTime: Long
        get() = this.postedAt.toJobPostSortTime()
}



data class JobResponse(
    val success: Boolean,
    val jobId: String? = null,
    val message: String
)