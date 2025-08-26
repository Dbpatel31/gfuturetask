package com.example.gfuture_dhruv_task.domain.usecase

import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.repository.NewsRepositoryImpl
import kotlinx.coroutines.flow.Flow

class GetSavedArticlesUseCase(private val repository: NewsRepositoryImpl) {
    operator fun invoke(): Flow<List<ArticleEntity>> = repository.getSavedArticles()
}