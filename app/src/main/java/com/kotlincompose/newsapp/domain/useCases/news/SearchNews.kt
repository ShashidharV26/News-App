package com.kotlincompose.newsapp.domain.useCases.news

import androidx.paging.PagingData
import com.kotlincompose.newsapp.domain.model.Article
import com.kotlincompose.newsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class SearchNews(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(searchQuery: String, source: List<String>): Flow<PagingData<Article>>{
        return newsRepository.searchNews(
            searchQuery = searchQuery,
            source = source
        )
    }
}