package com.kotlincompose.newsapp.presentation.signup

import com.kotlincompose.newsapp.domain.model.User

sealed class SignupEvents {

    data class OnSignup(val user: User): SignupEvents()
}