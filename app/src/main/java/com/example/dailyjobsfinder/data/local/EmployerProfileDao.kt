package com.example.dailyjobsfinder.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface EmployerProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: EmployerProfileEntity)

    @Query("SELECT * FROM employer_profiles WHERE uid = :uid")
    suspend fun getProfileById(uid: String): EmployerProfileEntity?
}
