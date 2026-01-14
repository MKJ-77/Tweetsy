package com.example.tweetsy.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.tweetsy.R

@Composable
fun TweetDetailScreen(tweetId: String, onBack: () -> Boolean) {
    Box(
        modifier = Modifier.fillMaxHeight(.8f)
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .paint(painter = painterResource(R.drawable.ic_launcher_background))
        ,
        contentAlignment = Alignment.Center
    ){

    }
}