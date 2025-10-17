package com.example.syl_login.data

class UserRepositoryException(
    message: String,
    cause: Throwable? = null
) : Exception(message, cause)