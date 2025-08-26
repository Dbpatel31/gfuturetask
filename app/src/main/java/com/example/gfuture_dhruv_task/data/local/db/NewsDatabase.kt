package com.example.gfuture_dhruv_task.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.gfuture_dhruv_task.data.local.model.ArticleEntity

@Database(entities = [ArticleEntity::class], version = 1, exportSchema = false)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun articleDao(): ArticleDao
}