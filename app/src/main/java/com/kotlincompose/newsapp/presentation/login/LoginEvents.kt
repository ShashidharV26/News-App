package com.kotlincompose.newsapp.presentation.login

import android.os.Message

sealed class LoginEvents {

    object EmailExist: LoginEvents()
    data class LoginStatus(val status: Boolean, val message: String): LoginEvents()
}