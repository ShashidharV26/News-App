package com.kotlincompose.newsapp.room

import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {

    val allUsers: Flow<List<UserData>> = userDao.getAllUsers()

    suspend fun addUser(user: UserData) {
        userDao.insertUser(user)
    }
}