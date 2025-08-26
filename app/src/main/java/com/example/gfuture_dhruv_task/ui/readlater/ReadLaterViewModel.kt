package com.example.gfuture_dhruv_task.ui.readlater

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.domain.usecase.GetSavedArticlesUseCase
import com.example.gfuture_dhruv_task.domain.usecase.SaveArticleUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ReadLaterViewModel(
    private val getSavedArticlesUseCase: GetSavedArticlesUseCase,
    private val saveArticleUseCase: SaveArticleUseCase
) : ViewModel() {

    val savedArticles: StateFlow<List<ArticleEntity>> = getSavedArticlesUseCase()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun saveArticle(article: ArticleEntity) {
        viewModelScope.launch {
            saveArticleUseCase(article)
        }
    }

    fun deleteArticle(url: String) {
        viewModelScope.launch {
            getSavedArticlesUseCase.invoke()
        }
    }
}