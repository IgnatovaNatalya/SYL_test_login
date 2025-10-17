package com.example.syl_login.domain

import com.example.syl_login.data.UserEntity

data class User(
    val email: String,
    val password: String
)

fun UserEntity.toDomain(): User {
    return User(
        email = this.email,
        password = this.password
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        email = this.email,
        password = this.password
    )
}