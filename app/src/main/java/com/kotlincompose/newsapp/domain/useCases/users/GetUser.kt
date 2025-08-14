package com.kotlincompose.newsapp.domain.useCases.users

import com.kotlincompose.newsapp.domain.model.User
import com.kotlincompose.newsapp.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class GetUser(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(email: String): User?{
       return userRepository.getUserByEmail(email)
    }
}