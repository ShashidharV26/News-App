package com.kotlincompose.newsapp.presentation.bookmark

import com.kotlincompose.newsapp.domain.model.Article

data class BookmarkState(
    val articles: List<Article> = emptyList()
)
