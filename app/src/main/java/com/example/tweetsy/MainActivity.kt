package com.example.tweetsy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tweetsy.ui.theme.TweetsyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        /*        // Fetching Tweets Working
        //        lifecycleScope.launch {
        //            try {
        //                val response = tweetsyApi.getTweets("\$[?(@.category == \"android\")]")
        //                if (response.isSuccessful) {
        //                    val tweets = response.body() ?: emptyList()
        //                    Log.d("MKJ", "Android tweets: $tweets")
        //                } else {
        //                    Log.e("MKJ", "API Error: ${response.code()}")
        //                }
        //            } catch (e: Exception) {
        //                Log.e("MKJ", "Network error", e)
        //            }
        //        }

                // Fetching Categories Working
        //        GlobalScope.launch {
        //            val response = tweetsyApi.getCategory()
        //            Log.d("MKJ", "getAllCategories: ${response.body().toString()}")
        //        }
        */

        setContent {
            TweetsyTheme {
                App()
            }
        }
    }
}
