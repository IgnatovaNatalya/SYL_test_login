package com.example.syl_login.core

object EmailValidator {
    fun validate(email: String): ValidationResult {
        if (email.isBlank()) return ValidationResult.Empty
        if (email.contains(" ")) return ValidationResult.Invalid("Email should not contain spaces")
        if (!email.contains("@")) return ValidationResult.Invalid("Email should contain @ ")
        if (!email.contains(".")) return ValidationResult.Invalid("Email should contain .")
        return ValidationResult.Valid
    }
}