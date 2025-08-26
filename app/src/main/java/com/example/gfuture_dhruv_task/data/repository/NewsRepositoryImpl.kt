package com.example.gfuture_dhruv_task.data.repository

import com.example.gfuture_dhruv_task.data.local.db.ArticleDao
import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.remote.api.NewsApiService
import com.example.gfuture_dhruv_task.data.remote.api.RetrofitInstance
import com.example.gfuture_dhruv_task.data.remote.model.ArticleDto
import com.example.gfuture_dhruv_task.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn


class NewsRepositoryImpl (
    private val api: NewsApiService,
    private val dao: ArticleDao
) {

    private val apicall = RetrofitInstance.api


    suspend fun getTeslaNews(timeDate:String): List<ArticleDto> {
        return try {
            val response = api.getTeslaNews(
                query = "tesla",
                fromDate = timeDate,
                sortBy = "publishedAt",
                apiKey = "06c1333b72b44ac2a8e1a53c4a5d921e"
            )
            response.articles
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun saveArticle(article: ArticleEntity) {
        dao.insertArticle(article)
    }


    fun getSavedArticles(): Flow<List<ArticleEntity>> {
        return dao.getAllArticles()
    }


    suspend fun deleteArticle(url: String) {
        dao.deleteArticle(url)
    }
}