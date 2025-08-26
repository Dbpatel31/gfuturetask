package com.example.gfuture_dhruv_task.ui.readlater

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.gfuture_dhruv_task.domain.usecase.GetSavedArticlesUseCase
import com.example.gfuture_dhruv_task.domain.usecase.SaveArticleUseCase

class ReadLaterViewModelFactory(
    private val getSavedArticlesUseCase: GetSavedArticlesUseCase,
    private val saveArticleUseCase: SaveArticleUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReadLaterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReadLaterViewModel(getSavedArticlesUseCase, saveArticleUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}