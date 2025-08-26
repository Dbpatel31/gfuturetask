package com.example.gfuture_dhruv_task.ui.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.gfuture_dhruv_task.R
import com.example.gfuture_dhruv_task.data.local.db.NewsDatabase
import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.remote.api.RetrofitInstance
import com.example.gfuture_dhruv_task.data.repository.NewsRepositoryImpl
import com.example.gfuture_dhruv_task.ui.adapter.ArticleAdapter
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var viewModel: HomeViewModel
    private lateinit var adapter: ArticleAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = Room.databaseBuilder(
            requireContext().applicationContext,
            NewsDatabase::class.java,
            "news_db"
        ).build()

        val articleDao = database.articleDao()


        viewModel = HomeViewModel(articleDao)

        adapter = ArticleAdapter { article ->

            val bundle = bundleOf("article" to article)
            findNavController().navigate(R.id.action_home_to_details, bundle)
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.articles.observe(viewLifecycleOwner) { list ->
                    adapter.submitList(list)
                }
            }
        }
    }
}