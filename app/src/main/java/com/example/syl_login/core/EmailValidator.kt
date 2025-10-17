package com.example.syl_login.core

object EmailValidator {
    private const val EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\$"

    fun validate(email: String): ValidationResult {
        return when {
            email.isBlank() -> ValidationResult.Empty
            !email.matches(EMAIL_PATTERN.toRegex()) -> ValidationResult.Invalid("Invalid email format")
            email.contains(" ") -> ValidationResult.Invalid("Email should not contain spaces")
            else -> ValidationResult.Valid
        }
    }
}