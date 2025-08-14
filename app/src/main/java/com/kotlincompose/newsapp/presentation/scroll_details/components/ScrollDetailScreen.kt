package com.kotlincompose.newsapp.presentation.scroll_details.components

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.paging.compose.LazyPagingItems
import com.kotlincompose.newsapp.domain.model.Article
import com.kotlincompose.newsapp.presentation.details.DetailsEvent
import com.kotlincompose.newsapp.presentation.details.components.DetailsTopBar

@Composable
fun ScrollDetailScreen(
    articles: LazyPagingItems<Article>,
    event: (DetailsEvent) -> Unit
) {

    val context = LocalContext.current

    val pagerState = rememberPagerState(initialPage = 0) {
        articles.itemCount
    }

    val article = pagerState.currentPage

    Column {
        DetailsTopBar(
            onBrowsingClick = {
                Intent(Intent.ACTION_VIEW).also {
                    it.data = articles[article]?.url?.toUri()
                    if (it.resolveActivity(context.packageManager) != null) {
                        context.startActivity(it)
                    }
                }
            },
            onShareClick = {
                Intent(Intent.ACTION_SEND).also {
                    it.putExtra(Intent.EXTRA_TEXT, articles[article]?.url)
                    it.type = "text/plain"
                    if (it.resolveActivity(context.packageManager) != null) {
                        context.startActivity(it)
                    }
                }
            },
            onBookmarkClick = {
                event(DetailsEvent.UpsertDeleteArticle(articles[article]!!))
            }
        )

        VerticalPager(state = pagerState){ index ->
            ScrollDetailArticleCard(article = articles[index]!!)
        }
    }


}