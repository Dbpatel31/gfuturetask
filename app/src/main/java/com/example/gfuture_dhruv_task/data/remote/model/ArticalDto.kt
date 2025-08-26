package com.example.gfuture_dhruv_task.data.remote.model

import android.os.Parcel
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class ArticleDto(
    val source: SourceDto?,
    val author: String?,
    val title: String?,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val publishedAt: String?,
    val content: String?
):Parcelable

@Parcelize
data class SourceDto(
    val id: String?,
    val name: String?
) : Parcelable

