package com.kotlincompose.newsapp.presentation.news_navigator

import android.widget.SearchView
import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.paging.compose.collectAsLazyPagingItems
import com.kotlincompose.newsapp.R
import com.kotlincompose.newsapp.domain.model.Article
import com.kotlincompose.newsapp.presentation.bookmark.BookmarkScreen
import com.kotlincompose.newsapp.presentation.bookmark.BookmarkViewModel
import com.kotlincompose.newsapp.presentation.details.DetailsEvent
import com.kotlincompose.newsapp.presentation.details.DetailsViewModel
import com.kotlincompose.newsapp.presentation.details.components.DetailsScreen
import com.kotlincompose.newsapp.presentation.home.HomeScreen
import com.kotlincompose.newsapp.presentation.home.HomeViewModel
import com.kotlincompose.newsapp.presentation.login.LoginScreen
import com.kotlincompose.newsapp.presentation.login.LoginViewModel
import com.kotlincompose.newsapp.presentation.navgraph.Route
import com.kotlincompose.newsapp.presentation.news_navigator.components.BottomNavigationItem
import com.kotlincompose.newsapp.presentation.news_navigator.components.NewsBottomNavigation
import com.kotlincompose.newsapp.presentation.profile.ProfileScreen
import com.kotlincompose.newsapp.presentation.scroll_details.ScrollDetailsViewModel
import com.kotlincompose.newsapp.presentation.scroll_details.components.ScrollDetailScreen
import com.kotlincompose.newsapp.presentation.search.SearchScreen
import com.kotlincompose.newsapp.presentation.search.SearchViewModel

@Composable
fun NewsNavigator(

) {

    val bottomNavigationItems = remember {
        listOf(
            BottomNavigationItem(R.drawable.ic_home, "Home"),
            BottomNavigationItem(R.drawable.ic_search, "Search"),
            BottomNavigationItem(R.drawable.ic_bookmark, "Bookmark"),
            BottomNavigationItem(R.drawable.person,"Profile")
        )
    }

    val navController = rememberNavController()

    val backStackState = navController.currentBackStackEntryAsState().value

    var selectedItem by rememberSaveable {
        mutableIntStateOf(0)
    }

    selectedItem = remember(key1 = backStackState) {
        when (backStackState?.destination?.route) {
            Route.ScrollDetailScreen.route -> 0
            Route.SearchScreen.route -> 1
            Route.BookmarkScreen.route -> 2
            Route.ProfileScreen.route -> 3
            else -> 0
        }
    }


    val isBottomBarVisible = remember(key1 = backStackState) {
        backStackState?.destination?.route == Route.ScrollDetailScreen.route ||
                backStackState?.destination?.route == Route.SearchScreen.route ||
                backStackState?.destination?.route == Route.BookmarkScreen.route ||
                backStackState?.destination?.route == Route.ProfileScreen.route
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        bottomBar = {
            if (isBottomBarVisible) {
                NewsBottomNavigation(
                    items = bottomNavigationItems,
                    selected = selectedItem,
                    onItemClick = { index ->
                        when (index) {
                            0 -> navigateToTap(
                                navController = navController,
                                route = Route.ScrollDetailScreen.route
                            )

                            1 -> navigateToTap(
                                navController = navController,
                                route = Route.SearchScreen.route
                            )

                            2 -> navigateToTap(
                                navController = navController,
                                route = Route.BookmarkScreen.route
                            )

                            3 -> navigateToTap(
                                navController = navController,
                                route = Route.ProfileScreen.route
                            )
                        }
                    }
                )
            }
        }
    ) {
        val bottomPadding = it.calculateBottomPadding()
        NavHost(
            navController = navController,
            startDestination = Route.ScrollDetailScreen.route,
            modifier = Modifier
                .padding(bottom = bottomPadding)
        ) {
            composable(route = Route.ScrollDetailScreen.route) { backStackEntry ->
                val viewModel: ScrollDetailsViewModel = hiltViewModel()
                val articles = viewModel.news.collectAsLazyPagingItems()
                if (viewModel.sideEffect != null) {
                    Toast.makeText(LocalContext.current, viewModel.sideEffect, Toast.LENGTH_SHORT)
                        .show()
                    viewModel.onEvent(DetailsEvent.RemoveSideEffect)
                }
                ScrollDetailScreen(
                    articles,
                    event = viewModel::onEvent
                )
            }


            composable(route = Route.HomeScreen.route) { backStackEntry ->
                val viewModel: HomeViewModel = hiltViewModel()
                val articles = viewModel.news.collectAsLazyPagingItems()
                HomeScreen(
                    articles = articles,
                    navigateToSearch = {
                        navigateToTap(navController, Route.SearchScreen.route)
                    },
                    navigateToDetails = { article ->
                        navigateToDetails(
                            navController = navController,
                            article = article
                        )

                    }
                )
            }

            composable(route = Route.SearchScreen.route) {
                val viewModel: SearchViewModel = hiltViewModel()
                val state = viewModel.state.value
                SearchScreen(
                    state = state,
                    event = viewModel::onEvent,
                    navigateToDetails = { article ->
                        navigateToDetails(
                            navController = navController,
                            article = article
                        )
                    })

            }

            composable(route = Route.DetailsScreen.route) {
                val viewModel: DetailsViewModel = hiltViewModel()
                if (viewModel.sideEffect != null) {
                    Toast.makeText(LocalContext.current, viewModel.sideEffect, Toast.LENGTH_SHORT)
                        .show()
                    viewModel.onEvent(DetailsEvent.RemoveSideEffect)
                }
                navController.previousBackStackEntry?.savedStateHandle?.get<Article?>("article")
                    ?.let { article ->
                        DetailsScreen(
                            article = article,
                            event = viewModel::onEvent,
                            navigateUp = { navController.navigateUp() }
                        )
                    }
            }

            composable(route = Route.BookmarkScreen.route) {
                val viewModel: BookmarkViewModel = hiltViewModel()
                val state = viewModel.state.value
                BookmarkScreen(
                    state = state,
                    navigateToDetails = { article ->
                        navigateToDetails(
                            navController = navController,
                            article = article
                        )
                    }
                )
            }

            composable(route = Route.ProfileScreen.route) {
                ProfileScreen()
            }
        }
    }

}


private fun navigateToTap(
    navController: NavController,
    route: String
) {
    navController.navigate(route) {
        navController.graph.startDestinationRoute?.let { homeScree ->
            popUpTo(homeScree) {
                saveState = true
            }
            restoreState = true
            launchSingleTop = true
        }
    }
}

private fun navigateToDetails(navController: NavController, article: Article) {
    navController.currentBackStackEntry?.savedStateHandle?.set("article", article)
    navController.navigate(
        route = Route.DetailsScreen.route
    )
}



















