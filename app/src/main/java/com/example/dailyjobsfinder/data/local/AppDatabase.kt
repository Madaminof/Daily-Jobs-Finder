package com.example.dailyjobsfinder.data.local
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        EmployerProfileEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun employerProfileDao(): EmployerProfileDao
}