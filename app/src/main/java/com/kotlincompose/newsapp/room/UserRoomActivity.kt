package com.kotlincompose.newsapp.room

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kotlincompose.newsapp.ui.theme.NewsAppTheme

class UserRoomActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NewsAppTheme {
                val userVM: UserViewModel = viewModel()
                UserScreen(userVM)
            }
        }
    }
}

