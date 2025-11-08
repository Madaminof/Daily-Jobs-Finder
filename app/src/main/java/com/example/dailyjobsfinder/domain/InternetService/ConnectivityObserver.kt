package com.example.dailyjobsfinder.domain.InternetService

import kotlinx.coroutines.flow.Flow

interface ConnectivityObserver {
    fun observe(): Flow<Status>

    enum class Status {
        Available, Lost, Losing, Unavailable
    }
}