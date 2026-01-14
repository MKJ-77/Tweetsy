package com.example.tweetsy.screens

import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.ui.theme.categoryTextStyle
import com.example.tweetsy.viewModel.CategoryViewModel

@Composable
@Preview(showBackground = true)
fun ExploreScreen() {
    val categoryViewModel: CategoryViewModel  = viewModel()
    val categoryList: State<List<String>> = categoryViewModel.categories.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 12.dp, vertical = 20.dp),
    ) {
        Text(
            "Explore",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.W700,
            fontSize = 38.sp,
            color = MaterialTheme.colorScheme.primary

        )
        Spacer(modifier = Modifier.padding(16.dp))
        Text(
            "Awesome quotes from our community",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.W500,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.padding(14.dp))
        TweetCategorySelector(categoryList.value.distinct())
        TweetsGrid()
    }
}

@Composable
private fun TweetCategorySelector(categoryList: List<String> = emptyList()) {

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(categoryList) { category ->
            CategorySelectorBox(
                category = category, modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun CategorySelectorBox(category: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.padding(4.dp), elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        ), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        )
    ) {
        Text(
            text = category,
            style = categoryTextStyle,
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 16.dp)

        )
    }
}

@Composable
private fun TweetsGrid() {
    val tweets = listOf(
        Tweet(
            category = "android",
            text = "Android rewards patience; every crash is just the OS teaching you one more edge case 🤖🐞",
            author = "Jake Wharton"
        ),
        Tweet(
            category = "android",
            text = "If your Android app works on the weirdest low-end device in the office, it will probably work everywhere 📱🌍",
            author = "Chris Banes"
        ),
        Tweet(
            category = "android",
            text = "Great Android apps respect context, battery, and bandwidth more than they worship any framework ⚡📶",
            author = "CommonsWare"
        ),
        Tweet(
            category = "java",
            text = "Java is less about syntax and more about designing clean, predictable systems ☕🧠",
            author = "Joshua Bloch"
        ),
        Tweet(
            category = "java",
            text = "Good Java code reads like a story; bad Java code reads like a puzzle nobody wants to solve 📖🧩",
            author = "Brian Goetz"
        ),
        Tweet(
            category = "python",
            text = "Python indentation errors hurt your feelings more than your build 🐍😢",
            author = "Guido van Rossum"
        ),
        Tweet(
            category = "cpp",
            text = "C++ learning curve? More like learning cliff with dragons 🐉⬇️",
            author = "Bjarne Stroustrup"
        ),
        Tweet(
            category = "webd",
            text = "Web development is turning vague ideas into pixels people actually click 🌐🖱️",
            author = "Addy Osmani"
        ),
        Tweet(
            category = "genai",
            text = "Generative AI is a junior dev that never sleeps but always needs a review 🤖🧐",
            author = "Andrej Karpathy"
        ),
        Tweet(
            category = "blockchain",
            text = "Blockchain replaces 'trust me' with 'verify me' and writes it into code ⛓️✅",
            author = "Vitalik Buterin"
        )
    )
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(8.dp),  // Reduced for small screens
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(
            items = tweets,
            span = { tweet ->
                val isWide = shouldBeWide(tweet.text)
                if (isWide) GridItemSpan(maxLineSpan)
                else GridItemSpan(1)
            }
        ) { tweet ->
            val isWide = shouldBeWide(tweet.text)
            TweetCard(tweet, isWide)
        }
    }
}

@Composable
private fun TweetCard(tweet: Tweet, isWide: Boolean) {
    Card(
        modifier = Modifier
            .fillMaxWidth(.5f)
            .heightIn(min = 110.dp, max = if (isWide) 180.dp else 140.dp),  // ✅ No clipping
        colors = CardDefaults.cardColors(containerColor = Color.Black),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),  // Reduced padding for small screens
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = tweet.text,
                style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.sp),
                color = Color.White,
                lineHeight = 18.sp,
                maxLines = 4
            )
            Text(
                text = "— ${tweet.author}",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 12.sp),
                color = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}


fun shouldBeWide(text: String): Boolean {
    val wordCount = text.split(" ").size
    val charCount = text.length

    // Rule 1: More than 8 words = wide (needs more space)
    if (wordCount > 8) return true

    // Rule 2: Very short (under 30 chars) = wide (looks better full-width)
    if (charCount < 30) return true

    // Rule 3: Medium length with many short words = wide
    val avgWordLength = charCount.toFloat() / maxOf(1, wordCount)
    if (wordCount > 5 && avgWordLength < 6) return true

    // Default: alternate for visual balance
    return charCount % 70 < 35  // Simple alternation
}

//@Composable
//private fun TweetCard(tweet: Tweet, isWide: Boolean) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .aspectRatio(if (isWide) 2.2f else 1.3f),
//        colors = CardDefaults.cardColors(containerColor = Color.Black),
//        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(20.dp),
//            verticalArrangement = Arrangement.SpaceBetween
//        ) {
//            Text(
//                text = tweet.text,
//                style = MaterialTheme.typography.bodyLarge,
//                color = Color.White,
//                lineHeight = 22.sp,
//                maxLines = if (isWide) 3 else 5
//            )
//            Text(
//                text = "— ${tweet.author}",
//                style = MaterialTheme.typography.titleMedium,
//                color = Color.White.copy(alpha = 0.8f),
//                modifier = Modifier.align(Alignment.End)
//            )
//        }
//    }
//}
