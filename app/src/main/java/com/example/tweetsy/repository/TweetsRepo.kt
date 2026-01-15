package com.example.tweetsy.repository

import android.util.Log
import com.example.tweetsy.api.TweetsyApi
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.model.TweetResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TweetsRepo @Inject constructor(
    private val tweetsyApi: TweetsyApi
) {

    init {
        Log.d("TweetsRepo", "Repo instance: ${hashCode()}")
    }

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories

    private val _tweets = MutableStateFlow<List<Tweet>>(emptyList())
    val tweets: StateFlow<List<Tweet>> = _tweets

    // 🔥 SELECTED TWEET CACHE
    private val _selectedTweet = MutableStateFlow<Tweet?>(null)
    val selectedTweet: StateFlow<Tweet?> = _selectedTweet

    suspend fun getCategories() {
        val response = tweetsyApi.getCategory()
        if (response.isSuccessful && response.body() != null) {
            _categories.emit(response.body()!!)
        }
    }

    suspend fun getTweets(category: String) {
        val response =
            tweetsyApi.getTweets("\$[?(@.category == \"$category\")]")

        if (response.isSuccessful && response.body() != null) {
            _tweets.emit(response.body()!!.map { it.toTweet() })
        }
    }

    // 🔑 Cache selected tweet
    fun selectTweet(tweet: Tweet) {
        _selectedTweet.value = tweet
    }

    private fun TweetResponse.toTweet(): Tweet {
        val safeText = text ?: "Unknown quote"
        val safeAuthor = author ?: "Unknown author"
        val safeCategory = category ?: "general"

        return Tweet(
            id = generateId(safeText, safeAuthor, safeCategory),
            text = safeText,
            author = safeAuthor,
            category = safeCategory
        )
    }

    private fun generateId(
        text: String,
        author: String,
        category: String
    ): String {
        return "${category}_${author}_${text.hashCode()}"
    }
}
