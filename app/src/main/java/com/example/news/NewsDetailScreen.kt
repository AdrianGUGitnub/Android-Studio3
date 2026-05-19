package com.example.news

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.news.NewsItemConfig.DefaultPadding
import com.example.news.data.NewsBo

private const val STRING = ""

@Composable
fun NewsDetailScreen(news: NewsBo, modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        NewsDetailImage(imageResId = news.imageResId)
        Column(modifier = Modifier.padding(DefaultPadding)) {
            Text(
                text = news.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            NewsAuthorSection(
                avatarResId = news.author.avatarResId,
                name = news.author.name,
                lastName = news.author.lastName,
                date = news.date,
                readingTime = news.readingTime
            )
            HorizontalDivider(modifier = Modifier.padding(top = DefaultPadding, bottom = 1.dp))
            NewsContent(
                title = STRING,
                description = news.blog.description,
                body = news.blog.body
            )
        }
    }
}
@Composable
private fun NewsDetailImage(imageResId: Int) {
    Image(
        painter = painterResource(id = imageResId),
        contentDescription = null,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f),
        contentScale = ContentScale.Crop
    )
}
@Composable
private fun NewsAuthorSection(
    avatarResId: Int, name: String,
    lastName: String, date: String,
    readingTime: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(id = avatarResId),
            contentDescription = null,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = "$name $lastName",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "$date · $readingTime",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}
@Composable
private fun NewsContent(title: String, description: String, body: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold
    )
    Spacer(modifier = Modifier.height(1.dp))
    val styledBody = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                shadow = Shadow(
                    color = Color.LightGray,
                    offset = Offset(2f, 2f)
                )
            )
        ) {
            append("$description\n\n")
        }
        append(body)
    }
    Text(
        text = styledBody,
        style = MaterialTheme.typography.bodyLarge,
        lineHeight = 24.sp
    )
}