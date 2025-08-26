package com.example.gfuture_dhruv_task.domain.repository

import com.example.gfuture_dhruv_task.data.remote.api.NewsApiService
import com.example.gfuture_dhruv_task.data.remote.model.ArticleDto

class NewsRepository(private val apiService: NewsApiService) {

    suspend fun fetchTeslaNews(): List<ArticleDto> {
        val calendar = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"))
        calendar.add(java.util.Calendar.DAY_OF_MONTH, -1)
        val fromDate = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).apply {
            timeZone = java.util.TimeZone.getTimeZone("UTC")
        }.format(calendar.time)
        val response = apiService.getTeslaNews(fromDate=fromDate)
        return response.articles
    }
}