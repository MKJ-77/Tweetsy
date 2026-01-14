package com.example.tweetsy.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateHome: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(1500)
        onNavigateHome()
    }
}