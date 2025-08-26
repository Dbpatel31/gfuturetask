package com.example.gfuture_dhruv_task.data.mapper

import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity
import com.example.gfuture_dhruv_task.data.remote.model.ArticleDto

fun ArticleDto.toEntity(): ArticleEntity {
    return ArticleEntity(
        url = url ?: "",
        title = title,
        description = description,
        content = content,
        urlToImage = urlToImage
    )
}