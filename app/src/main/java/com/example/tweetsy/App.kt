package com.example.tweetsy

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tweetsy.screens.*
import com.example.tweetsy.utils.Routes
import com.example.tweetsy.viewModel.CategoryViewModel
import com.example.tweetsy.viewModel.TweetsViewModel

@Composable
fun App() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Splash.route
    ) {

        composable(Routes.Splash.route) {
            SplashScreen(
                onNavigateHome = {
                    navController.navigate(Routes.Home.route) {
                        popUpTo(Routes.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.Home.route) {
            HomeScreen(
                navigateToExploreScreen = {
                    navController.navigate(Routes.Explore.route)
                }
            )
        }

        composable(Routes.Explore.route) {

            val categoryViewModel: CategoryViewModel = hiltViewModel()
            val tweetsViewModel: TweetsViewModel = hiltViewModel()

            ExploreScreen(
                categoryViewModel = categoryViewModel,
                tweetsViewModel = tweetsViewModel,
                onTweetClick = { tweetId ->
                    navController.navigate(
                        Routes.TweetDetail.createRoute(tweetId)
                    )
                }
            )
        }

        composable(
            route = Routes.TweetDetail.route
        ) { backStackEntry ->

            val tweetId = backStackEntry.arguments?.getString("tweetId") ?: ""

            TweetDetailScreen(
                tweetId = tweetId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
