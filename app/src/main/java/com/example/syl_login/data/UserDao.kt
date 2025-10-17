package com.example.syl_login.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Query("SELECT * FROM users ORDER BY created_at DESC LIMIT 1")
    suspend fun getLatestUser(): UserEntity?

    @Insert
    suspend fun insertUser(user: UserEntity): Long

    @Query("DELETE FROM users")
    suspend fun clearAllUsers()

    // Дополнительные методы, если понадобятся
    @Query("SELECT * FROM users ORDER BY created_at DESC")
    suspend fun getAllUsers(): List<UserEntity>

    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUserCount(): Int

    @Query("DELETE FROM users WHERE email = :email")
    suspend fun deleteUserByEmail(email: String)
}