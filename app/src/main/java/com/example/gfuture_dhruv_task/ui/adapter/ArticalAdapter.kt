package com.example.gfuture_dhruv_task.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.gfuture_dhruv_task.R
import com.example.gfuture_dhruv_task.data.remote.model.ArticleDto

class ArticleAdapter(
    private val onClick: (ArticleDto) -> Unit
) : ListAdapter<ArticleDto, ArticleAdapter.ArticleVH>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleVH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_artical, parent, false)
        return ArticleVH(view)
    }

    override fun onBindViewHolder(holder: ArticleVH, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ArticleVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivArticle: ImageView = itemView.findViewById(R.id.ivArticle)
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)

        fun bind(article: ArticleDto) {
            tvTitle.text = article.title
            tvDescription.text = article.description
            Glide.with(itemView.context)
                .load(article.urlToImage)
                .placeholder(R.drawable.ic_launcher_background)
                .into(ivArticle)

            itemView.setOnClickListener { onClick(article) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ArticleDto>() {
        override fun areItemsTheSame(oldItem: ArticleDto, newItem: ArticleDto) = oldItem.url == newItem.url
        override fun areContentsTheSame(oldItem: ArticleDto, newItem: ArticleDto) = oldItem == newItem
    }
}