package com.example.dailyjobsfinder.presentation.HomeScreen.EmployerHomescreen.Profile

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyjobsfinder.data.local.EmployerProfileEntity
import com.example.dailyjobsfinder.data.repository.AuthRepositoryImpl
import com.example.dailyjobsfinder.domain.repository.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EmployerProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    val authRepository: AuthRepositoryImpl

) : ViewModel() {

    val currentUid1 = authRepository.currentUser?.uid



    private val _profile = MutableStateFlow<EmployerProfileEntity?>(null)
    val profile: StateFlow<EmployerProfileEntity?> = _profile

    init {
        loadProfileFromRoom()
    }
    private fun loadProfileFromRoom() {
        viewModelScope.launch {
            try {
                val entity = profileRepository.getProfile(currentUid1.toString())
                _profile.value = entity
                Log.d("DB_CHECK", entity.toString())

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun saveProfile(uid: String = currentUid1.toString(), companyName: String, photoUrl: String?) {
        viewModelScope.launch {
            try {
                profileRepository.saveProfile(uid, companyName, photoUrl)
                _profile.value = profileRepository.getProfile(uid)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
