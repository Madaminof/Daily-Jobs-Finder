package com.example.dailyjobsfinder.presentation.JobPostViewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyjobsfinder.data.repository.AuthRepositoryImpl
import com.example.dailyjobsfinder.domain.model.Job
import com.example.dailyjobsfinder.domain.repository.JobRepository
import com.example.dailyjobsfinder.domain.usecase.GetJobsByEmployerUseCase
import com.example.dailyjobsfinder.domain.usecase.PostJobUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

data class JobManagementState(
    val isLoading: Boolean = false,
    val jobsList: List<Job> = emptyList(),
    val currentJob: Job? = null,
    val successMessage: String? = null,
    val errorMessage: String? = null
)

@HiltViewModel
class JobManagementViewModel @Inject constructor(
    private val postJobUseCase: PostJobUseCase,
    private val getJobsUseCase: GetJobsByEmployerUseCase,
    private val jobRepository: JobRepository,
    val authRepository: AuthRepositoryImpl
) : ViewModel() {

    private val _state = MutableStateFlow(JobManagementState())
    val state: StateFlow<JobManagementState> = _state.asStateFlow()

    var deletingJobId by mutableStateOf<String?>(null)
        private set

    fun postJob(job: Job, onSuccess: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(isLoading = true, errorMessage = null, successMessage = null) }

            val employerId = authRepository.currentUser?.uid ?: run {
                _state.update { it.copy(errorMessage = "Foydalanuvchi topilmadi") }
                return@launch
            }

            val jobToPost = job.copy(employerId = employerId)

            postJobUseCase(jobToPost)
                .onSuccess {
                    _state.update { it.copy(successMessage = "E’lon muvaffaqiyatli joylandi") }
                    onSuccess()
                }
                .onFailure { e ->
                    _state.update { it.copy(errorMessage = e.message ?: "Xatolik yuz berdi") }
                }

            _state.update { it.copy(isLoading = false) }
        }
    }
    fun loadEmployerJobs(employerId: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val jobsList = withContext(Dispatchers.IO) {
                    getJobsUseCase(employerId)
                        .filter { it.employerId == employerId }
                }
                _state.update { it.copy(jobsList = jobsList, isLoading = false) }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        errorMessage = "E'lonlarni yuklashda xatolik: ${e.localizedMessage}",
                        isLoading = false
                    )
                }
            }
        }
    }
    fun deleteJob(jobId: String, employerId: String) {
        if (jobId.isBlank()) {
            _state.update { it.copy(errorMessage = "O‘chirish uchun Job ID zarur.") }
            return
        }
        viewModelScope.launch {
            deletingJobId = jobId
            try {
                val response = withContext(Dispatchers.IO) {
                    jobRepository.deleteJob(jobId)
                }
                if (response.success) {
                    val updatedJobs = _state.value.jobsList.toMutableList().apply {
                        removeAll { it.id == jobId }
                    }
                    _state.update {
                        it.copy(
                            jobsList = updatedJobs,
                            successMessage = response.message,
                            errorMessage = null
                        )
                    }
                } else {
                    _state.update {
                        it.copy(
                            errorMessage = response.message,
                            successMessage = null
                        )
                    }
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        errorMessage = "O‘chirishda xatolik: ${e.localizedMessage}",
                        successMessage = null
                    )
                }
            } finally {
                deletingJobId = null
            }
        }
    }
    fun updateJob(job: Job, onSuccess: () -> Unit = {}, onError: (String) -> Unit = {}) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, errorMessage = null, successMessage = null)
            try {
                val response = jobRepository.updateJob(job)
                _state.value = _state.value.copy(
                    isLoading = false,
                    successMessage = "Ish e'loningiz yangilandi"
                )
                onSuccess()
                loadEmployerJobs(job.employerId)
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    errorMessage = e.localizedMessage ?: "Xatolik yuz berdi"
                )
                onError(e.localizedMessage ?: "Xatolik yuz berdi")
            }
        }
    }
    fun clearMessages() {
        _state.update { it.copy(successMessage = null, errorMessage = null) }
    }


}







