package com.example.gfuture_dhruv_task.ui.readlater

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.gfuture_dhruv_task.R
import com.example.gfuture_dhruv_task.data.local.db.ArticleDao
import com.example.gfuture_dhruv_task.data.local.db.NewsDatabase
import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.remote.api.NewsApiService
import com.example.gfuture_dhruv_task.data.remote.api.RetrofitInstance
import com.example.gfuture_dhruv_task.data.repository.NewsRepositoryImpl
import com.example.gfuture_dhruv_task.domain.usecase.GetSavedArticlesUseCase
import com.example.gfuture_dhruv_task.domain.usecase.SaveArticleUseCase
import com.example.gfuture_dhruv_task.ui.adapter.ArticleAdapter
import com.example.gfuture_dhruv_task.ui.adapter.ReadLaterAdapter
import kotlinx.coroutines.launch

class ReadLaterFragment : Fragment(R.layout.fragment_read_later) {

    private lateinit var viewModel: ReadLaterViewModel
    private lateinit var adapter: ReadLaterAdapter
    companion object {
        fun newInstance() = ReadLaterFragment()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = Room.databaseBuilder(
            requireContext().applicationContext,
            NewsDatabase::class.java,
            "news_db"
        ).build()
        val articleDao = database.articleDao()
        val repository = NewsRepositoryImpl(RetrofitInstance.api, articleDao)
        val getSavedArticlesUseCase = GetSavedArticlesUseCase(repository)
        val saveArticleUseCase = SaveArticleUseCase(repository)

        val factory = ReadLaterViewModelFactory(getSavedArticlesUseCase, saveArticleUseCase)

        viewModel = ViewModelProvider(requireActivity(), factory).get(ReadLaterViewModel::class.java)

        adapter = ReadLaterAdapter { article ->

                findNavController().navigate(
                    R.id.action_details_to_readLater,
                    Bundle().apply {
                        putParcelable("article", article)
                    }
            )
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.rvSavedArticles)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.savedArticles.collect { list ->
                    adapter.submitList(list)
                }
            }
        }
    }
}