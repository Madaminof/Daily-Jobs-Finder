package com.example.dailyjobsfinder.di

import android.content.Context
import androidx.room.Room
import com.example.dailyjobsfinder.data.local.AppDatabase
import com.example.dailyjobsfinder.data.local.EmployerProfileDao
import com.example.dailyjobsfinder.data.repository.ProfileRepositoryImpl
import com.example.dailyjobsfinder.domain.repository.ProfileRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ProfileModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "daily_jobs_db"
        )
            .fallbackToDestructiveMigration()
            .build()

    }

    @Provides
    @Singleton
    fun provideEmployerProfileDao(
        appDatabase: AppDatabase
    ): EmployerProfileDao {
        return appDatabase.employerProfileDao()
    }

    @Module
    @InstallIn(SingletonComponent::class)
    abstract class ProfileBindModule {

        @Binds
        @Singleton
        abstract fun bindProfileRepository(
            impl: ProfileRepositoryImpl
        ): ProfileRepository
    }
}
