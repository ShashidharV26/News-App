package com.kotlincompose.newsapp.presentation.signup

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kotlincompose.newsapp.domain.model.User
import com.kotlincompose.newsapp.domain.useCases.users.UsersUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val usersUseCases: UsersUseCases
) : ViewModel() {


   var signupResult by mutableStateOf<String?>(null)
       private set

    fun onEvent(signupEvents: SignupEvents){
        when(signupEvents){
            is SignupEvents.OnSignup -> {
                addNewUser(signupEvents.user)
            }
        }
    }

    private fun addNewUser(user: User){
        viewModelScope.launch {
            signupResult = if(usersUseCases.addUser(user)){
                "User Created Successfully.\nPlease go back and Login."
            }else{
                "Email Already Exist.\nPlease go back and Login."
            }
        }
    }

}