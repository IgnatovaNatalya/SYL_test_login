package com.example.syl_login.core

object PasswordValidator {
    fun validate(password: String): ValidationResult {
        return when {
            password.isBlank() -> ValidationResult.Empty
            password.length < 8 -> ValidationResult.Invalid("Password must be at least 8 characters")
            !password.any { it.isUpperCase() } -> ValidationResult.Invalid("Password must contain at least one uppercase letter")
            !password.any { it.isDigit() } -> ValidationResult.Invalid("Password must contain at least one digit")
            !password.any { !it.isLetterOrDigit() } -> ValidationResult.Invalid("Password must contain at least one special character")
            else -> ValidationResult.Valid
        }
    }
}