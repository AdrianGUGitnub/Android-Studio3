package com.example.news.navigation

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.news.NewsDetailScreen
import com.example.news.NewsListScreen
import com.example.news.R
import com.example.news.data.NewsProvider
import com.example.news.navigation.NewsDestinations.NEWS_ID_ARG

object NewsDestinations {
    const val NEWS_LIST = "news_list"
    const val NEWS_ID_ARG = "newsId"
    const val NEWS_DETAIL = "news_detail"
}

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    searchQuery: String,
    isSearchActive: Boolean,
    onQueryChange: (String) -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    if (isLandscape) {
        LandscapeLayout(searchQuery, isSearchActive, onQueryChange)
    } else {
        NavHost(
            navController = navController,
            startDestination = NewsDestinations.NEWS_LIST,
            modifier = modifier
        ) {
            composable(NewsDestinations.NEWS_LIST) {
                NewsListScreen(
                    query = searchQuery,
                    isSearchActive = isSearchActive,
                    onNewsClick = { news ->
                        navController.navigate("news_detail/${news.id}")
                    }
                )
            }
            composable(NewsDestinations.NEWS_DETAIL) { backStackEntry ->
                val newsId = backStackEntry.arguments?.getString(NEWS_ID_ARG)?.toIntOrNull()
                val news = NewsProvider.newsList.find { it.id == newsId }
                news?.let { NewsDetailScreen(news = it) }
            }
        }
    }
}
@Composable
fun LandscapeLayout(query: String, isSearchActive: Boolean, onQueryChange: (String) -> Unit) {
    var selectedNews by remember { mutableStateOf(NewsProvider.newsList.first()) }
    Row(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.weight(1f)) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 2.dp)
                    .height(52.dp),
                placeholder = { Text(text = stringResource(id = R.string.search), fontSize = 18.sp) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.search),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(40.dp).padding(start = 8.dp)
                    )
                },
                singleLine = true,
                textStyle = TextStyle(fontSize = 18.sp,
                    platformStyle = PlatformTextStyle(includeFontPadding = false)),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.LightGray.copy(alpha = 0.3f),
                    unfocusedContainerColor = Color.LightGray.copy(alpha = 0.3f),
                    focusedIndicatorColor = Color.Gray,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Color.Black
                )
            )
            NewsListScreen(
                query = query,
                isSearchActive = isSearchActive,
                modifier = Modifier.weight(1f),
                onNewsClick = { news ->
                    selectedNews = news
                }
            )
        }
        VerticalDivider(thickness = 1.dp, color = Color.LightGray)
        NewsDetailScreen(news = selectedNews,modifier = Modifier.weight(2f))
    }
}
