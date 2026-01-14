package com.example.tweetsy.api

import com.example.tweetsy.model.Tweet
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers

interface TweetsyApi {


    // this is the query should be passed as category in getTweets() "\$[?(@.category == \"android\")]"
    @GET("/v3/b/695a8b3cae596e708fc483ad?meta=false")
    suspend fun getTweets(@Header("X-JSON-Path") category: String): Response<List<Tweet>>


    @GET("/v3/b/695a8b3cae596e708fc483ad?meta=false")
    @Headers("X-JSON-Path: $..category")
    suspend fun getCategory(): Response<List<String>>
}
