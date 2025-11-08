package com.example.dailyjobsfinder.presentation.HomeScreen.WorkerHomescreen.WorkerViewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyjobsfinder.domain.InternetService.ConnectivityObserver
import com.example.dailyjobsfinder.domain.repository.JobRepository
import com.example.dailyjobsfinder.presentation.JobPostViewmodel.JobManagementState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class WorkerViewmodel @Inject constructor(
    private val jobRepository: JobRepository,
    connectivityObserver: ConnectivityObserver
    ):ViewModel(){

    private val _isOnline = MutableStateFlow(ConnectivityObserver.Status.Available)
    val isOnline = _isOnline.asStateFlow()

    init {
        viewModelScope.launch {
            connectivityObserver.observe().collect { status ->
                _isOnline.value = status
            }
        }
    }

    private val _state = MutableStateFlow(JobManagementState())
    val state: StateFlow<JobManagementState> = _state.asStateFlow()

    fun loadAllJobs() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                jobRepository.getAllJobPosts()
                    .collect { jobs ->
                        _state.update { currentState ->
                            currentState.copy(
                                jobsList = jobs,
                                isLoading = false
                            )
                        }
                    }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false
                    )
                }
            }
        }
    }
}