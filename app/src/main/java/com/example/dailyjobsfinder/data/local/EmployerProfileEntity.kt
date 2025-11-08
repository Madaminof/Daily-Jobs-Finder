package com.example.dailyjobsfinder.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employer_profiles")
data class EmployerProfileEntity(
    @PrimaryKey
    val uid: String,
    val companyName: String? = null,
    val photoUrl: String? = null,
    val sbcjsbc:String
)