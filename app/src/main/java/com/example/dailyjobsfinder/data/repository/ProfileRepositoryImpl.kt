package com.example.dailyjobsfinder.data.repository

import com.example.dailyjobsfinder.data.local.EmployerProfileDao
import com.example.dailyjobsfinder.data.local.EmployerProfileEntity
import com.example.dailyjobsfinder.domain.repository.ProfileRepository
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val employerProfileDao: EmployerProfileDao
) : ProfileRepository {

    override suspend fun saveProfile(uid: String, companyName: String, photoUrl: String?) {
        val profile = EmployerProfileEntity(uid = uid, companyName = companyName, photoUrl = photoUrl, sbcjsbc = "scs")
        employerProfileDao.insertProfile(profile)
    }

    override suspend fun getProfile(uid: String): EmployerProfileEntity? {
        return employerProfileDao.getProfileById(uid)
    }
}
