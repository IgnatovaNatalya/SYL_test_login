package com.example.syl_login.domain

interface UserRepository {
    suspend fun saveUser(user: User)
    suspend fun getLatestUser(): User?
}