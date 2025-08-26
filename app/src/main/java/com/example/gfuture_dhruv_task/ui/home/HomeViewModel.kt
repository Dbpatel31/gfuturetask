package com.example.gfuture_dhruv_task.ui.home

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gfuture_dhruv_task.data.local.db.ArticleDao
import com.example.gfuture_dhruv_task.data.remote.api.NewsApiService
import com.example.gfuture_dhruv_task.data.remote.api.RetrofitInstance
import com.example.gfuture_dhruv_task.data.remote.model.ArticleDto
import com.example.gfuture_dhruv_task.data.repository.NewsRepositoryImpl

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


class HomeViewModel(articleDao: ArticleDao): ViewModel() {

    private val repository = NewsRepositoryImpl(RetrofitInstance.api,articleDao)

    private val _articles = MutableLiveData<List<ArticleDto>>()
    val articles: LiveData<List<ArticleDto>> get() = _articles

    init {
        fetchTeslaNews()
    }
    fun fetchTeslaNews() {
        viewModelScope.launch {
            try {
                val calendar = Calendar.getInstance()
                calendar.add(Calendar.DAY_OF_MONTH, -1)
                val fromDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(calendar.time)
                val result = repository.getTeslaNews(fromDate)
                _articles.value = result
            } catch (e: Exception) {
                Log.e("HomeViewModel", "Error fetching news: ${e.message}")
                _articles.value = emptyList()
            }
        }
    }
}