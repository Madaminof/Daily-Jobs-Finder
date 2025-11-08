package com.example.dailyjobsfinder.domain.usecase

import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.domain.model.JobResponse
import com.example.dailyjobsfinder.domain.repository.JobRepository
import javax.inject.Inject

class PostJobUseCase @Inject constructor(
    private val repository: JobRepository
) {
    suspend operator fun invoke(job: Job): Result<JobResponse> {
        return try {
            if (job.title.isBlank() || job.price.isBlank()) {
                return Result.failure(Exception("Sarlavha va narx kiritilishi shart."))
            }

            val response = repository.postJob(job)
            if (response.success) {
                Result.success(response)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
