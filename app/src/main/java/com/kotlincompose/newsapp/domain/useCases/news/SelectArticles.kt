package com.kotlincompose.newsapp.domain.useCases.news

import com.kotlincompose.newsapp.data.local.NewsDao
import com.kotlincompose.newsapp.domain.model.Article
import com.kotlincompose.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class SelectArticles(
    private val newsRepository: NewsRepository
) {

    operator fun invoke(): Flow<List<Article>>{
        return newsRepository.selectArticle()
    }
}