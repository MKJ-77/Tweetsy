package com.example.tweetsy.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tweetsy.repository.TweetsRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CategoryViewModel @Inject constructor(private val tweetsRepo: TweetsRepo) : ViewModel() {
    val categories : StateFlow<List<String>>
        get() = tweetsRepo.categories
    init {
        viewModelScope.launch {
            Log.d("MKJ", "category view Model: called Again ")
            tweetsRepo.getCategories()
        }
    }
}