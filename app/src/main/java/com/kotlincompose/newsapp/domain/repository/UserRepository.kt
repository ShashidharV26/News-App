package com.kotlincompose.newsapp.domain.repository

import com.kotlincompose.newsapp.domain.model.User

interface UserRepository {

    suspend fun addUser(user: User): Boolean

    suspend fun deleteUserByEmail(email: String): Boolean

    suspend fun getUserByEmail(email: String): User?

    suspend fun updateUserByEmail(user: User): User?

    suspend fun updateUserDetailsByEmail(
        email: String,
        name: String?,
        mobNum: String?,
        password: String?
    ): User?


}