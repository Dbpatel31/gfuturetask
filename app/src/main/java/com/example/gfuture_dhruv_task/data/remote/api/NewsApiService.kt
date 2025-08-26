package com.example.gfuture_dhruv_task.data.remote.api

import com.example.gfuture_dhruv_task.data.remote.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("v2/everything")
    suspend fun getTeslaNews(
        @Query("q") query: String = "tesla",
        @Query("from") fromDate: String ,
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("apiKey") apiKey: String = "06c1333b72b44ac2a8e1a53c4a5d921e"
    ): NewsResponse
}