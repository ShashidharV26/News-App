package com.kotlincompose.newsapp.domain.useCases.users

data class UsersUseCases(
    val addUser: AddUser,
    val getUser: GetUser,
    val updateUser: UpdateUser,
    val deleteUser: DeleteUser,
    val updateUserDetails: UpdateUserDetails
)
