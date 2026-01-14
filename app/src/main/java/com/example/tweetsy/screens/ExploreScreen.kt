package com.example.tweetsy.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.viewModel.CategoryViewModel
import com.example.tweetsy.viewModel.TweetsViewModel

@Composable
fun ExploreScreen(
    categoryViewModel: CategoryViewModel,
    tweetsViewModel: TweetsViewModel,
    onTweetClick: (String) -> Unit
) {
    var selectedCategory by rememberSaveable() { mutableStateOf("android") }

    val categoryList by categoryViewModel.categories.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 12.dp, vertical = 20.dp)
    ) {

        Text(
            text = "Explore",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            fontSize = 38.sp,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.padding(12.dp))

        Text(
            text = "Awesome quotes from our community",
            style = MaterialTheme.typography.bodyMedium,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.padding(12.dp))

        TweetCategorySelector(
            categoryList = categoryList.distinct(),
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )

        Spacer(modifier = Modifier.padding(8.dp))

        TweetsGrid(
            category = selectedCategory,
            tweetsViewModel = tweetsViewModel,
            onTweetClick = onTweetClick

        )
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
    category: String,
    tweetsViewModel: TweetsViewModel,
    onTweetClick: (String) -> Unit,
) {
    val tweets by tweetsViewModel.tweets.collectAsState()

    LaunchedEffect(category) {
        tweetsViewModel.getTweets(category)
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
        modifier = Modifier.fillMaxSize()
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
                onClick = { onTweetClick(tweet.id) }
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
