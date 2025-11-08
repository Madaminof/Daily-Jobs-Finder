package com.example.dailyjobsfinder.di

import com.example.dailyjobsfinder.data.Network.JobService
import com.example.dailyjobsfinder.data.repository.JobRepositoryImpl
import com.example.dailyjobsfinder.domain.repository.JobRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://6907112cb1879c890ed8b7bc.mockapi.io/api/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }
    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }
    @Provides
    @Singleton
    fun provideJobService(retrofit: Retrofit): JobService =
        retrofit.create(JobService::class.java)

    @Provides
    @Singleton
    fun provideJobRepository(api: JobService): JobRepository =
        JobRepositoryImpl(api)



}
