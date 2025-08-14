package com.kotlincompose.newsapp.domain.useCases.news

import com.kotlincompose.newsapp.data.local.NewsDao
import com.kotlincompose.newsapp.domain.model.Article
import com.kotlincompose.newsapp.domain.repository.NewsRepository

class DeleteArticle(
    private val newsRepository: NewsRepository
) {

    suspend operator fun invoke(article: Article) {
        newsRepository.deleteArticle(article)
    }
}