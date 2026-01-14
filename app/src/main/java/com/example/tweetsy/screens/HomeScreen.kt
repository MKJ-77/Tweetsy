package com.example.tweetsy.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tweetsy.R
import com.example.tweetsy.ui.theme.dmSerifDisplayTextStyle
import com.example.tweetsy.ui.theme.poppinsTextStyle

@Composable
fun HomeScreen(navigateToExploreScreen: @Composable ()-> Unit) {
    val verticalScroll = rememberScrollState()
    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
                .verticalScroll(verticalScroll),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {

            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .heightIn(240.dp)
                    .fillMaxWidth(.75f)
                    .background(Color.Black),
                contentScale = ContentScale.Fit,
            )
            Spacer(modifier = Modifier.heightIn(24.dp))
            Text(
                text = "Tweetsy",
                style = dmSerifDisplayTextStyle,
                fontSize = 36.sp
            )
            Spacer(modifier = Modifier.heightIn(24.dp))
            Text(
                text = LoremIpsum(20).values.first(),
                style = poppinsTextStyle,
                textAlign = TextAlign.Center,
                fontSize = 12.sp,
            )
            Spacer(modifier = Modifier.padding(24.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth(.8f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.onSurface)
                    .padding(6.dp)
                    .clickable(
                        onClick = {navigateToExploreScreen}
                    ),
            ) {
                Text(
                    "Inspire me",
                    modifier = Modifier.align(Alignment.Center),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.displaySmall
                )
            }
        }
    }
}