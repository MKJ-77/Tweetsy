package com.example.tweetsy.state

import com.example.tweetsy.model.Tweet

sealed interface TweetDetailUiState {

    object Loading : TweetDetailUiState

    data class Success(
        val tweet: Tweet
    ) : TweetDetailUiState

    data class Error(
        val message: String
    ) : TweetDetailUiState
}