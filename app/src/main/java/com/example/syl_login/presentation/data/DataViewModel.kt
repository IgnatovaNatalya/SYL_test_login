package com.example.syl_login.presentation.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.syl_login.domain.User
import com.example.syl_login.domain.UserRepository
import kotlinx.coroutines.launch

class DataViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _userState = MutableLiveData<User?>()
    private val _loadingState = MutableLiveData<Boolean>()
    private val _errorState = MutableLiveData<String?>()

    val userState: LiveData<User?> get() = _userState
    val loadingState: LiveData<Boolean> get() = _loadingState
    val errorState: LiveData<String?> get() = _errorState

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            try {
                _loadingState.value = true
                _errorState.value = null

                val user = userRepository.getLatestUser()
                _userState.value = user

            } catch (e: Exception) {
                _errorState.value = "Failed to load user data: ${e.message}"
            } finally {
                _loadingState.value = false
            }
        }
    }

    fun retry() {
        loadUserData()
    }
}