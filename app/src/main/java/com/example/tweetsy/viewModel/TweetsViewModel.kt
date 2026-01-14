package com.example.tweetsy.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.repository.TweetsRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class TweetsViewModel @Inject constructor(private val tweetsRepo: TweetsRepo) : ViewModel(){

    val tweets : StateFlow<List<Tweet>>
        get() = tweetsRepo.tweets
    init {
        viewModelScope.launch {
            tweetsRepo.getTweets("android")
        }
    }
    private var currentCategory: String? = null
    fun getTweets(category: String) {
        if (category == currentCategory) return
        currentCategory = category
        viewModelScope.launch {
            tweetsRepo.getTweets(category)
        }
    }
}