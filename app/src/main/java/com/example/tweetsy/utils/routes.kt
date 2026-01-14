package com.example.tweetsy.utils

sealed class Routes(val route: String) {

    object Splash : Routes("splash")

    object Home : Routes("home")

    object Explore : Routes("explore")

    object TweetDetail : Routes("tweet_detail/{tweetId}") {
        fun createRoute(tweetId: String) = "tweet_detail/$tweetId"
    }
}
