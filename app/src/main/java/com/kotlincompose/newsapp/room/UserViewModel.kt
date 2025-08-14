package com.kotlincompose.newsapp.room

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDataBase.getInstance(application).userDao()
    private val userRepo = UserRepository(userDao)

    val allUsers: LiveData<List<UserData>> = userRepo.allUsers.asLiveData()

    val user = userRepo.allUsers.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun adduser(name: String, email: String) {
        viewModelScope.launch {
            userRepo.addUser(
                UserData(
                    name = name,
                    email = email
                )
            )
        }
    }

    fun addNewUser(user: UserData) {
        viewModelScope.launch {
            userRepo.addUser(user)
        }
    }
}