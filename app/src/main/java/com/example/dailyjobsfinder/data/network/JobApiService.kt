package com.example.dailyjobsfinder.data.network

import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.domain.model.JobResponse
import retrofit2.http.*

interface JobApiService {

    @POST("jobs/JobPosts")
    suspend fun postJob(@Body job: Job): JobResponse

    @GET("jobs/JobPosts")
    suspend fun getJobsByEmployer(
        @Query("employerId") employerId: String
    ): List<Job>

    @PUT("jobs/JobPosts/{id}")
    suspend fun updateJob(
        @Path("id") id: String,
        @Body job: Job
    ): JobResponse

    @DELETE("jobs/JobPosts/{id}")
    suspend fun deleteJob(
        @Path("id") id: String
    ): JobResponse

    @GET("jobs/JobPosts")
    suspend fun getJobsAll(): List<Job>
}
