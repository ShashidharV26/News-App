package com.kotlincompose.newsapp.data.local.repository

import com.kotlincompose.newsapp.data.local.UserDao
import com.kotlincompose.newsapp.domain.model.User
import com.kotlincompose.newsapp.domain.repository.UserRepository

class UserRepositoryImpl(
    private val userDao: UserDao
) : UserRepository {
    override suspend fun addUser(user: User): Boolean {
        val existingUser = userDao.getUserByEmail(user.uEmail)
        return if (existingUser == null) {
            userDao.addNewUser(user)
            true
        } else {
            false
        }
    }

    override suspend fun deleteUserByEmail(email: String): Boolean {
        userDao.deleteUserByEmail(email)
        val userExist = userDao.getUserByEmail(email)
        return userExist == null
    }

    override suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)
    }

    override suspend fun updateUserByEmail(user: User): User? {
        val userUpdated = userDao.updateUser(user)
        return if (userUpdated > 0) {
            userDao.getUserByEmail(user.uEmail)
        } else {
            null
        }
    }

    override suspend fun updateUserDetailsByEmail(
        email: String, name: String?,
        mobNum: String?,
        password: String?
    ): User? {
        val existingDetails = userDao.getUserByEmail(email)
        return if (existingDetails != null) {
            val updatedUserDetails = existingDetails.copy(
                id = existingDetails.id,
                uName = name ?: existingDetails.uName,
                uMobNum = mobNum ?: existingDetails.uMobNum,
                uPassword = password ?: existingDetails.uPassword
            )
            val userUpdated = userDao.updateUser(updatedUserDetails)
            return if (userUpdated > 0) {
                userDao.getUserByEmail(email)
            } else {
                null
            }
        } else {
            null
        }
    }

}