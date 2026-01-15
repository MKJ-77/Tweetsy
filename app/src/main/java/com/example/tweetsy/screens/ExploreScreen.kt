package com.example.tweetsy.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.state.ExploreUiState
import com.example.tweetsy.viewModel.TweetsViewModel

@Composable
fun ExploreScreen(
    tweetsViewModel: TweetsViewModel,
    onNavigateToDetail: (String) -> Unit
) {
    val uiState by tweetsViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        tweetsViewModel.navigateToDetail.collect { tweetId ->
            onNavigateToDetail(tweetId)
        }
    }
    when (uiState) {

        is ExploreUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Loading quotes...")
            }
        }

        is ExploreUiState.Error -> {
            val message = (uiState as ExploreUiState.Error).message

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(message)
            }
        }

        is ExploreUiState.Success -> {
            val state = uiState as ExploreUiState.Success

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 20.dp)
            ) {

                Text(
                    text = "Explore",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Awesome quotes from our community",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.height(12.dp))

                TweetCategorySelector(
                    categoryList = state.categories,
                    selectedCategory = state.selectedCategory,
                    onCategorySelected = tweetsViewModel::onCategorySelected
                )

                Spacer(Modifier.height(8.dp))

                TweetsGrid(
                    tweets = state.tweets,
                    onTweetSelected = tweetsViewModel::onTweetSelected
                )
            }
        }
    }
}


@Composable
private fun TweetCategorySelector(
    categoryList: List<String>,
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        items(categoryList) { category ->
            CategorySelectorBox(
                category = category,
                isSelected = category == selectedCategory,
                onClick = { onCategorySelected(category) }
            )
        }
    }
}


@Composable
fun CategorySelectorBox(
    category: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.tertiaryContainer
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Text(
            text = category.uppercase(),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            color = if (isSelected) Color.White else Color.Black,
            style = MaterialTheme.typography.labelLarge
        )
    }
}


@Composable
private fun TweetsGrid(
    tweets: List<Tweet>,
    onTweetSelected: (Tweet) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = tweets,
            span = {
                if (it.text.length > 80)
                    GridItemSpan(maxLineSpan)
                else
                    GridItemSpan(1)
            }
        ) { tweet ->
            TweetCard(
                tweet = tweet,
                isWide = tweet.text.length > 80,
                onClick = {
                    onTweetSelected(tweet)
                }
            )

        }
    }
}


@Composable
private fun TweetCard(
    tweet: Tweet,
    isWide: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp, max = if (isWide) 180.dp else 150.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.Black),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = tweet.text,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White,
                lineHeight = 22.sp,
                maxLines = 5
            )

            Text(
                text = "— ${tweet.author}",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}
