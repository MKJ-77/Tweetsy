package com.example.tweetsy.viewModel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tweetsy.model.Tweet
import com.example.tweetsy.repository.TweetsRepo
import com.example.tweetsy.state.TweetDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class TweetDetailViewModel @Inject constructor(
    repo: TweetsRepo
) : ViewModel() {

    val uiState: StateFlow<TweetDetailUiState> =
        repo.selectedTweet
            .map { tweet ->
                if (tweet != null) {
                    TweetDetailUiState.Success(tweet)
                } else {
                    TweetDetailUiState.Error("Quote not found")
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = TweetDetailUiState.Loading
            )
}

