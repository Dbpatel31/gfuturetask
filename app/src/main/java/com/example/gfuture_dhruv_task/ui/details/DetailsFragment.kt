package com.example.gfuture_dhruv_task.ui.details

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.room.Room
import com.bumptech.glide.Glide
import com.example.gfuture_dhruv_task.R
import com.example.gfuture_dhruv_task.data.local.db.ArticleDao
import com.example.gfuture_dhruv_task.data.local.db.NewsDatabase
import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.remote.api.NewsApiService
import com.example.gfuture_dhruv_task.data.remote.api.RetrofitInstance
import com.example.gfuture_dhruv_task.data.remote.model.ArticleDto
import com.example.gfuture_dhruv_task.data.repository.NewsRepositoryImpl
import com.example.gfuture_dhruv_task.ui.readlater.ReadLaterFragment

class DetailsFragment : Fragment(R.layout.fragment_details) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val database = Room.databaseBuilder(
            requireContext().applicationContext,
            NewsDatabase::class.java,
            "news_db"
        ).build()
        val articleDao = database.articleDao()

        val repository = NewsRepositoryImpl(RetrofitInstance.api, articleDao)
        val viewModel: DetailsViewModel by activityViewModels {
            DetailsViewModelFactory(repository)
        }

        val article = arguments?.getParcelable<ArticleDto>("article")
        val ivArticle = view.findViewById<ImageView>(R.id.ivArticle)
        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvContent = view.findViewById<TextView>(R.id.tvContent)

        tvTitle.text = article?.title
        tvContent.text = article?.content
        Glide.with(view).load(article?.urlToImage).into(ivArticle)

        val articleEntity = ArticleEntity(
            url = article?.url ?: "",
            title = article?.title,
            description = article?.description,
            content = article?.content,
            urlToImage = article?.urlToImage
        )

        view.findViewById<Button>(R.id.btnSave).setOnClickListener {
            articleEntity?.let {
                viewModel.saveArticle(it)
                Toast.makeText(requireContext(), "Saved for later", Toast.LENGTH_SHORT).show()

                findNavController().navigate(R.id.action_details_to_readLater)
            }
        }
    }
}