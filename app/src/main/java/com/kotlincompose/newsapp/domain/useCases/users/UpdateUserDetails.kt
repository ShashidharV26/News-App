package com.kotlincompose.newsapp.domain.useCases.users

import com.kotlincompose.newsapp.domain.model.User
import com.kotlincompose.newsapp.domain.repository.UserRepository

class UpdateUserDetails(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(
        email: String,
        name: String? = null,
        mobNum: String? = null,
        password: String? = null
    ): User? {
        return userRepository.updateUserDetailsByEmail(email, name, mobNum, password)
    }
}