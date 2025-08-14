package com.kotlincompose.newsapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.kotlincompose.newsapp.domain.model.Article
import com.kotlincompose.newsapp.domain.model.User

@Database(entities = [Article::class, User::class], version = 3)
@TypeConverters(NewsTypeConvertor::class)
abstract class NewsDataBase : RoomDatabase() {

    abstract val newsDao: NewsDao

    abstract val userDao: UserDao
}