package com.example.tweetsy.utils



sealed class Routes(val routes: String) {
    object HomeScreen : Routes("HomeScreen")
    object SplashScreen : Routes("SplashScreen")
    object ExploreScreen : Routes("ExploreScreen")
    object TweetDetailScreen : Routes("TweetDetailScreem")

}
