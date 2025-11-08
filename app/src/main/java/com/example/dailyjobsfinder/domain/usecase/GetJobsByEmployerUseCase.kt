package com.example.dailyjobsfinder.domain.usecase

import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.domain.repository.JobRepository
import javax.inject.Inject

class GetJobsByEmployerUseCase @Inject constructor(
    private val repository: JobRepository
) {
    suspend operator fun invoke(employerId: String): List<Job> {
        if (employerId.isBlank()) {
            throw IllegalArgumentException("Employer ID bo'sh bo'lishi mumkin emas.")
        }

        return repository.getJobsByEmployer(employerId)
    }
}