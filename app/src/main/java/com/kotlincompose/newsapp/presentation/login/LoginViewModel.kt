package com.kotlincompose.newsapp.presentation.login

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotlincompose.newsapp.domain.useCases.users.UsersUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val usersUseCases: UsersUseCases
): ViewModel() {


    var loginStatus by mutableStateOf<String?>(null)

    var isEmailExist by mutableStateOf<Boolean>(false)

    var loginSuccess by mutableStateOf<Boolean>(false)


    fun validateAndLogin(email: String, password: String){
        viewModelScope.launch {
           val user = usersUseCases.getUser(email)
            if(user != null){
                if(user.uPassword == password){
                    Log.v("LoginVM", "valid user, login success $user")
                    loginStatus = "Login Success"
                    loginSuccess = true
                }else{
                    Log.v("LoginVM", "User does not exist, Register now")
                    loginStatus = "Incorrect Password"
                }
            }else{
                Log.v("LoginVM","Email/user does not exist")
               loginStatus = "Email/user does not exist"
            }
        }
    }

    fun checkUser(email: String){
        viewModelScope.launch {
            val user = usersUseCases.getUser(email)
            if(user != null){
                loginStatus = "Hi, ${user.uName}"
                isEmailExist = true
            }else{
                loginStatus = "Email Id Not Found!\nGet register first."
                isEmailExist = false
            }
        }
    }

}