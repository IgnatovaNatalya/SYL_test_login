package com.example.syl_login.core

sealed class ValidationResult {
    object Empty : ValidationResult()
    object Valid : ValidationResult()
    data class Invalid(val message: String) : ValidationResult()
}