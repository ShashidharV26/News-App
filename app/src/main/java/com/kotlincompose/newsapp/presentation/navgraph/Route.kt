package com.kotlincompose.newsapp.presentation.navgraph

sealed class Route(
    val route: String
) {

    object AppStartNavigation : Route("appStartNavigation")
    object LoginNav : Route("loginNav")
    object SignupNav : Route("signupNav")
    object NewsNavigation : Route("newsNavigation")

    object OnBoardingScreen : Route("onBoardingScreen")
    object LoginScreen : Route("loginScreen")
    object SignupScreen : Route("signupScreen")
    object NewsNavigationScreen : Route("newsNavigationScreen")

    object HomeScreen : Route("homeScreen")
    object ScrollDetailScreen : Route("scrollDetailScreen")
    object SearchScreen : Route("searchScreen")
    object BookmarkScreen : Route("bookmarkScreen")
    object DetailsScreen : Route("detailsScreen")
    object ProfileScreen : Route("profileScreen")
}