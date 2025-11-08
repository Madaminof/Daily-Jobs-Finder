package com.example.dailyjobsfinder.domain.repository


import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.domain.model.JobResponse
import kotlinx.coroutines.flow.Flow

interface JobRepository {
    suspend fun postJob(job: Job): JobResponse
    suspend fun getJobsByEmployer(employerId: String): List<Job>
    suspend fun updateJob(job: Job): JobResponse
    suspend fun deleteJob(jobId: String): JobResponse
    fun getAllJobPosts(): Flow<List<Job>>

}