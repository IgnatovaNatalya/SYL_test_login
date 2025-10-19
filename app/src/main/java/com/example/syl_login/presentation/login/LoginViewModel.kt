package com.example.syl_login.presentation.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.syl_login.core.EmailValidator
import com.example.syl_login.core.PasswordValidator
import com.example.syl_login.core.ValidationResult
import com.example.syl_login.domain.User
import com.example.syl_login.domain.UserRepository
import kotlinx.coroutines.launch

class LoginViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _emailState = MutableLiveData<String>()
    private val _passwordState = MutableLiveData<String>()
    private val _isButtonEnabled = MutableLiveData<Boolean>()
    private val _navigationEvent = MutableLiveData<Unit>()
    private val _emailError = MutableLiveData<String?>()
    private val _passwordError = MutableLiveData<String?>()

    val emailState: LiveData<String> get() = _emailState
    val passwordState: LiveData<String> get() = _passwordState
    val isButtonEnabled: LiveData<Boolean> get() = _isButtonEnabled
    val navigationEvent: LiveData<Unit> get() = _navigationEvent
    val emailError: LiveData<String?> get() = _emailError
    val passwordError: LiveData<String?> get() = _passwordError

    init {
        _emailState.value = ""
        _passwordState.value = ""
        _isButtonEnabled.value = false
        _emailError.value = null
        _passwordError.value = null
    }

    fun onEmailChanged(email: String) {
        _emailState.value = email
        validateEmail(email)
        validateForm()
    }

    fun onPasswordChanged(password: String) {
        _passwordState.value = password
        validatePassword(password)
        validateForm()
    }

    private fun validateEmail(email: String) {
        val validation = EmailValidator.validate(email)
        _emailError.value = when (validation) {
            is ValidationResult.Invalid -> validation.message
            ValidationResult.Empty -> "Email is required"
            else -> null
        }
    }

    private fun validatePassword(password: String) {
        val validation = PasswordValidator.validate(password)
        _passwordError.value = when (validation) {
            is ValidationResult.Invalid -> validation.message
            ValidationResult.Empty -> "Password is required"
            else -> null
        }
    }

    private fun validateForm() {
        val email = _emailState.value ?: ""
        val password = _passwordState.value ?: ""

        val emailValidation = EmailValidator.validate(email)
        val passwordValidation = PasswordValidator.validate(password)

        _isButtonEnabled.value = emailValidation is ValidationResult.Valid &&
                passwordValidation is ValidationResult.Valid
    }

    fun onLoginClick() {
        viewModelScope.launch {
            try {
                val email = _emailState.value ?: ""
                val password = _passwordState.value ?: ""

                val user = User(
                    email = email,
                    password = password
                )
                userRepository.saveUser(user)
                _navigationEvent.value = Unit
            } catch (e: Exception) {
                // Обработка ошибок сохранения
                // Можно добавить LiveData для отображения ошибок
            }
        }
    }

    fun onNavigated() {
        _navigationEvent.value = Unit
    }
}