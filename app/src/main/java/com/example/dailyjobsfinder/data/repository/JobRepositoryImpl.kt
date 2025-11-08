package com.example.dailyjobsfinder.data.repository

import com.example.dailyjobsfinder.data.network.JobApiService
import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.domain.model.JobResponse
import com.example.dailyjobsfinder.domain.repository.JobRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class JobRepositoryImpl @Inject constructor(
    private val jobService: JobApiService,
) : JobRepository {

    override suspend fun postJob(job: Job): JobResponse {
        delay(1000)
        return jobService.postJob(job)
    }

    override suspend fun getJobsByEmployer(employerId: String): List<Job> {
        return jobService.getJobsByEmployer(employerId)
    }

    override suspend fun updateJob(job: Job): JobResponse {
        return jobService.updateJob(job.id, job)
    }
    override suspend fun deleteJob(jobId: String): JobResponse {
        return jobService.deleteJob(jobId)
    }

    override fun getAllJobPosts(): Flow<List<Job>> = flow {
        try {
            val jobList = jobService.getJobsAll()

            emit(jobList)

        } catch (e: Exception) {
            throw e
        }
    }
}