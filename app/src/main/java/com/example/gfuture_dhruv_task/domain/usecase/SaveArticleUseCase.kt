package com.example.gfuture_dhruv_task.domain.usecase

import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.repository.NewsRepositoryImpl

class SaveArticleUseCase(private val repository: NewsRepositoryImpl) {
    suspend operator fun invoke(article: ArticleEntity) {
        repository.saveArticle(article)
    }
}