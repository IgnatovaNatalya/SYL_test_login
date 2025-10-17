package com.example.syl_login.data

import com.example.syl_login.domain.User
import com.example.syl_login.domain.UserRepository
import com.example.syl_login.domain.toDomain

class UserRepositoryImpl(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun saveUser(user: User) {
        try {
            val userEntity = UserEntity(
                email = user.email,
                password = user.password
            )
            userDao.insertUser(userEntity)
        } catch (e: Exception) {
            throw UserRepositoryException("Failed to save user: ${e.message}", e)
        }
    }

    override suspend fun getLatestUser(): User? {
        return try {
            val userEntity = userDao.getLatestUser()
            userEntity?.toDomain()
        } catch (e: Exception) {
            throw UserRepositoryException("Failed to get user: ${e.message}", e)
        }
    }

    override suspend fun clearAllUsers() {
        try {
            userDao.clearAllUsers()
        } catch (e: Exception) {
            throw UserRepositoryException("Failed to clear users: ${e.message}", e)
        }
    }

    override suspend fun getAllUsers(): List<User> {
        return try {
            // Если нужно получить всех пользователей
            // userDao.getAllUsers().map { it.toDomain() }
            emptyList() // Заглушка, т.к. в ТЗ требуется только последний пользователь
        } catch (e: Exception) {
            throw UserRepositoryException("Failed to get all users: ${e.message}", e)
        }
    }
}