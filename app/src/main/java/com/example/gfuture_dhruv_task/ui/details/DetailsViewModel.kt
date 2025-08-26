package com.example.gfuture_dhruv_task.ui.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.repository.NewsRepositoryImpl
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val repository: NewsRepositoryImpl
) : ViewModel() {


    fun saveArticle(article: ArticleEntity) {
        viewModelScope.launch {
            repository.saveArticle(article)
        }
    }
}