package com.example.tweetsy.repository

import com.example.tweetsy.api.TweetsyApi
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.model.TweetResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class TweetsRepo @Inject constructor(private val tweetsyApi: TweetsyApi) {
    private val _categories  = MutableStateFlow<List<String>> (emptyList())
    val categories : StateFlow<List<String>>
        get() = this._categories
    private val _tweets  = MutableStateFlow<List<Tweet>> (emptyList())
    val tweets : StateFlow<List<Tweet>>
        get() = this._tweets



    suspend fun getCategories(){
        val response = tweetsyApi.getCategory()
        if (response.isSuccessful && response.body() != null){
            _categories.emit(response.body()!!)
        }
    }

    suspend fun getTweets(category: String){
        val response = tweetsyApi.getTweets("\$[?(@.category == \"$category\")]")
        if (response.isSuccessful && response.body() != null){
            _tweets.emit(response.body()!!)
        }
    }
}
