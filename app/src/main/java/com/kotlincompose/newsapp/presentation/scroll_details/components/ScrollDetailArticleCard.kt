package com.kotlincompose.newsapp.presentation.scroll_details.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import coil.compose.AsyncImage
import coil.decode.ImageSource
import coil.request.ImageRequest
import coil.size.Scale
import com.kotlincompose.newsapp.R
import com.kotlincompose.newsapp.domain.model.Article
import com.kotlincompose.newsapp.presentation.onboard.Dimens

@Composable
fun ScrollDetailArticleCard(
    article: Article
) {

    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(Dimens.MediumPadding1)
    ) {
        item {

            AsyncImage(
                model = ImageRequest.Builder(context = context).data(article.urlToImage).build(),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimens.ArticleImageHeight)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(Dimens.MediumPadding1))

            Text(
                text = article.title,
                style = MaterialTheme.typography.bodyMedium,
                color = colorResource(R.color.text_title)
            )

            Text(
                text = article.description,
                style = MaterialTheme.typography.bodySmall,
                color = colorResource(R.color.body)
            )


        }
    }

}