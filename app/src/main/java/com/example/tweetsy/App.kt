package com.example.tweetsy

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tweetsy.screens.ExploreScreen
import com.example.tweetsy.screens.HomeScreen
import com.example.tweetsy.screens.TweetDetailScreen
import com.example.tweetsy.utils.Routes


@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "HomeScreen") {
        composable(Routes.HomeScreen.routes) {
            HomeScreen(navigateToExploreScreen = { navController.navigate(ExploreScreen()) })
        }

        composable(Routes.TweetDetailScreen.routes) {
            TweetDetailScreen()
        }

        composable(Routes.ExploreScreen.routes) {
            ExploreScreen()
        }
        composable("SplashScreen") {
            SplashScreen()
        }

    }
}