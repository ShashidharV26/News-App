package com.kotlincompose.newsapp.data.remote.dto

import com.kotlincompose.newsapp.domain.model.Article

data class NewsResponse(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)