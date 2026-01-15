package com.example.tweetsy.state

import com.example.tweetsy.model.Tweet

sealed interface ExploreUiState {

    object Loading : ExploreUiState

    data class Success(
        val categories: List<String>,
        val tweets: List<Tweet>,
        val selectedCategory: String
    ) : ExploreUiState

    data class Error(
        val message: String
    ) : ExploreUiState
}
