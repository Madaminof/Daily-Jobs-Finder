package com.example.dailyjobsfinder.domain.repository
import com.example.dailyjobsfinder.data.local.EmployerProfileEntity

interface ProfileRepository {
    suspend fun saveProfile(uid: String, companyName: String, photoUrl: String?)
    suspend fun getProfile(uid: String): EmployerProfileEntity?
}
