package com.kotlincompose.newsapp.domain.useCases.users

import com.kotlincompose.newsapp.domain.model.User
import com.kotlincompose.newsapp.domain.repository.UserRepository

class AddUser(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(user: User): Boolean{
       return userRepository.addUser(user)
    }
}