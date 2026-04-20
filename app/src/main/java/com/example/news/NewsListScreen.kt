package com.example.news


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.news.data.NewsBo
import com.example.news.data.NewsProvider

object NewsItemConfig {
    val DefaultPadding = 16.dp
}

@Composable
fun NewsListScreen(
    query: String,
    modifier: Modifier = Modifier,
    onNewsClick: (NewsBo) -> Unit
) {
    val filteredNews = remember(query) {
        NewsProvider.newsList.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.blog.description.contains(query, ignoreCase = true) ||
                    it.author.name.contains(query, ignoreCase = true)
        }
    }
    if (filteredNews.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(id = R.string.no_results),
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    } else {
        LazyColumn(modifier = modifier.fillMaxWidth()) {
            item {
                Text(
                    text = stringResource(id = R.string.top),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )
            }
            itemsIndexed(
                items = filteredNews,
                key = { _, news -> news.id }
            ) { index, news ->
                if (index == 0) {
                    FeaturedNewsItem(news = news, onClick = { onNewsClick(news) })
                } else {
                    StandardNewsItem(news = news, onClick = { onNewsClick(news) })
                }
            }
        }
    }
}

@Composable
fun FeaturedNewsItem(news: NewsBo, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Image(
            painter = painterResource(id = news.imageResId),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = news.title,
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 16.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${news.author.name} ${news.author.lastName}",
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 12.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${news.date} · ${news.readingTime}",
                style = MaterialTheme.typography.headlineSmall,
                fontSize = 12.sp,
                lineHeight = 20.sp
            )
        }
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 1.dp,
            color = Color.LightGray
        )
    }
}

@Composable
fun StandardNewsItem(news: NewsBo, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(NewsItemConfig.DefaultPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = news.imageResId),
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(start = 12.dp))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(1.dp)
        ) {
            Text(
                text = news.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
            )
            Text(
                text = "${news.author.name} ${news.author.lastName}",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )
            Text(
                text = "${news.date} · ${news.readingTime}",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )
        }
    }
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        thickness = 0.5.dp,
        color = Color.LightGray
    )
}