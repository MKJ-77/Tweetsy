package com.example.tweetsy.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.repository.TweetsRepo
import com.example.tweetsy.state.ExploreUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class TweetsViewModel @Inject constructor(
    private val repo: TweetsRepo
) : ViewModel() {

    private val selectedCategory = MutableStateFlow("android")

    private val _navigateToDetail = MutableSharedFlow<String>()
    val navigateToDetail = _navigateToDetail

    private val isLoading = MutableStateFlow(true)

    val uiState: StateFlow<ExploreUiState> =
        combine(
            repo.categories,
            repo.tweets,
            selectedCategory,
            isLoading
        ) { categories, tweets, category, loading ->

            when {
                loading -> ExploreUiState.Loading

                categories.isEmpty() -> {
                    ExploreUiState.Error("No categories found")
                }

                else -> {
                    ExploreUiState.Success(
                        categories = categories.distinct(),
                        tweets = tweets,
                        selectedCategory = category
                    )
                }
            }

        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ExploreUiState.Loading
        )

    init {
        viewModelScope.launch {
            try {
                isLoading.value = true
                repo.getCategories()
                repo.getTweets(selectedCategory.value)
            } catch (e: Exception) {
                isLoading.value = false
            } finally {
                isLoading.value = false
            }
        }
    }

    fun onCategorySelected(category: String) {
        if (category == selectedCategory.value) return

        selectedCategory.value = category

        viewModelScope.launch {
            isLoading.value = true
            try {
                repo.getTweets(category)
            } catch (e: Exception) {
                // Optionally expose error state later
            } finally {
                isLoading.value = false
            }
        }
    }

    fun onTweetSelected(tweet: Tweet) {
        repo.selectTweet(tweet)

        viewModelScope.launch {
            _navigateToDetail.emit(tweet.id)
        }
    }
}