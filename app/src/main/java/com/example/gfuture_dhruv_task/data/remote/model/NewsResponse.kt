package com.example.gfuture_dhruv_task.data.remote.model

data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleDto>
)
