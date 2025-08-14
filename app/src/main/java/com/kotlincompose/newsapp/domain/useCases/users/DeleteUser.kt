package com.kotlincompose.newsapp.domain.useCases.users

import com.kotlincompose.newsapp.domain.repository.UserRepository

class DeleteUser(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(email: String): Boolean{
       return userRepository.deleteUserByEmail(email)
    }

}