package com.kotlincompose.newsapp.presentation.navgraph

import android.widget.Toast
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.kotlincompose.newsapp.presentation.bookmark.BookmarkScreen
import com.kotlincompose.newsapp.presentation.bookmark.BookmarkViewModel
import com.kotlincompose.newsapp.presentation.login.LoginEvents
import com.kotlincompose.newsapp.presentation.login.LoginScreen
import com.kotlincompose.newsapp.presentation.login.LoginViewModel
import com.kotlincompose.newsapp.presentation.news_navigator.NewsNavigator
import com.kotlincompose.newsapp.presentation.onboard.OnBoardingScreen
import com.kotlincompose.newsapp.presentation.onboard.OnboardingVM
import com.kotlincompose.newsapp.presentation.signup.SignupScreen
import com.kotlincompose.newsapp.presentation.signup.SignupViewModel

@Composable
fun NavGraph(
    startDestination: String
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        navigation(
            route = Route.AppStartNavigation.route,
            startDestination = Route.OnBoardingScreen.route
        ) {
            composable(
                route = Route.OnBoardingScreen.route
            ) {
                val viewModel: OnboardingVM = hiltViewModel()
                OnBoardingScreen(
                    event = viewModel::onEvent
                )
            }
        }

        navigation(
            route = Route.LoginNav.route,
            startDestination = Route.LoginScreen.route
        ) {
            composable(
                route = Route.LoginScreen.route
            ) {
                val viewModel: LoginViewModel = hiltViewModel()
                val loginStatus = viewModel.loginStatus
                var isEmailExist = viewModel.isEmailExist
                var loginSuccess = viewModel.loginSuccess

                if(loginSuccess){
                    navController.navigate(Route.NewsNavigationScreen.route)
                }

                LoginScreen(
                    checkUser = { email ->
                        viewModel.checkUser(email)
                    },
                    onLoginClick = { email, password ->
                        viewModel.validateAndLogin(
                            email = email,
                            password = password
                        )
                    },
                    onRegisterClick = {
                        navController.navigate(Route.SignupScreen.route)
                    },
                    isEmailExist = isEmailExist,
                    loginStatus = loginStatus
                )
            }

            composable(
                route = Route.SignupScreen.route
            ) {
                val viewModel: SignupViewModel = hiltViewModel()
                val signUpStatus = viewModel.signupResult

                SignupScreen(
                    onSignupEvents = viewModel::onEvent,
                    backToLogin = {
                        navController.popBackStack()
                    },
                    signupStatus = signUpStatus
                )
            }
        }

        navigation(
            route = Route.NewsNavigation.route,
            startDestination = Route.NewsNavigationScreen.route
        ) {
            composable(route = Route.NewsNavigationScreen.route) {
                NewsNavigator()
            }
        }
    }
}