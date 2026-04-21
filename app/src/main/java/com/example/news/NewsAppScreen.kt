package com.example.news

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.res.colorResource
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.news.navigation.AppNavigation

@Preview(showBackground = true, showSystemUi = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    var selectedItem by remember { mutableIntStateOf(0) }
    var isSearchActive by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val isDetailScreen = currentRoute?.contains("news_detail") == true
    Row(modifier = Modifier.fillMaxSize()) {
        if (isLandscape) {
            NewsNavigationRail(
                selectedItem = selectedItem,
                onItemSelected = { selectedItem = it }
            )
        }
        Scaffold(
            topBar = {
                if (!isLandscape || selectedItem == 1) {
                    NewsTopBar(
                        isSearchActive = isSearchActive,
                        searchQuery = searchQuery,
                        onQueryChange = { searchQuery = it },
                        onSearchIconClick = { isSearchActive = true },
                        onCloseSearch = {
                            isSearchActive = false
                            searchQuery = ""
                        },
                        focusRequester = focusRequester,
                        isLandscape = isLandscape,
                        selectedItem = selectedItem,
                        navController = navController,
                        isDetailScreen = isDetailScreen
                    )
                }
            },
            bottomBar = {
                if (!isLandscape) {
                    NewsBottomBar(
                        selectedItem = selectedItem,
                        onItemSelected = { selectedItem = it }
                    )
                }
            }
        ) { innerPadding -> AppNavigation(
                navController = navController,
                searchQuery = searchQuery,
                isSearchActive = if (isLandscape) true else isSearchActive,
                onQueryChange = { searchQuery = it },
                modifier = Modifier.padding(innerPadding)
        )
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsTopBar(
    isSearchActive: Boolean,
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    onSearchIconClick: () -> Unit,
    onCloseSearch: () -> Unit,
    focusRequester: FocusRequester,
    isLandscape: Boolean,
    selectedItem: Int,
    navController: NavHostController,
    isDetailScreen: Boolean
) {
    CenterAlignedTopAppBar(
        title = {
            if (isDetailScreen && !isLandscape) {
                Text(text = stringResource(id = R.string.android))
            } else if (selectedItem == 1) {
                Text(text = stringResource(id = R.string.nav_interests))
            } else if (isSearchActive) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                        .height(52.dp)
                        .focusRequester(focusRequester),
                    placeholder = { Text(text = stringResource(id = R.string.search), fontSize = 18.sp) },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.search),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = Modifier
                                .size(40.dp)
                                .padding(start = 8.dp)
                                .clickable { onCloseSearch() }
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
                LaunchedEffect(Unit) { focusRequester.requestFocus() }
            } else {
                Text(text = stringResource(id = R.string.title_name))
            }
        },
        navigationIcon = {
            if (isDetailScreen && !isLandscape) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        painter = painterResource(id = R.drawable.arrow),
                        contentDescription = null,
                        tint = Color.Unspecified
                    )
                }
            } else if (!isSearchActive) {
                Icon(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        },
        actions = {
            if (selectedItem == 0 && !isSearchActive && !isLandscape && !isDetailScreen) {
                IconButton(onClick = onSearchIconClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.search),
                        contentDescription = null,
                        tint = Color.Unspecified
                    )
                }
            }
        }
    )
}
@Composable
fun NewsBottomBar(selectedItem: Int, onItemSelected: (Int) -> Unit) {
    NavigationBar {
        val items = listOf(
            R.string.nav_news to R.drawable.home,
            R.string.nav_interests to R.drawable.list
        )
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItem == index,
                onClick = { onItemSelected(index) },
                label = { Text(text = stringResource(id = item.first)) },
                icon = { Icon(painter = painterResource(id = item.second), contentDescription = null,
                    tint = Color.Unspecified) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = colorResource(id = R.color.extraligt_red),
                    selectedIconColor = Color.Black,
                    unselectedIconColor = Color.Gray
                )
            )
        }
    }
}
@Composable
fun NewsNavigationRail(selectedItem: Int, onItemSelected: (Int) -> Unit) {
    NavigationRail(
        header = {
            Icon(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .size(32.dp),
                tint = Color.Unspecified
            )
        }
    ) {
        NavigationRailItem(
            selected = selectedItem == 0,
            onClick = { onItemSelected(0) },
            icon = { Icon(painterResource(R.drawable.home), null,
                tint = Color.Unspecified) },
            label = { Text(stringResource(R.string.nav_news)) },
            colors = NavigationRailItemDefaults.colors(
                indicatorColor = colorResource(id = R.color.extraligt_red),
                selectedIconColor = Color.Black,
                unselectedIconColor = Color.Gray
            )
        )
        NavigationRailItem(
            selected = selectedItem == 1,
            onClick = { onItemSelected(1) },
            icon = { Icon(painterResource(R.drawable.list), null,
                tint = Color.Unspecified) },
            label = { Text(stringResource(R.string.nav_interests)) },
            colors = NavigationRailItemDefaults.colors(
                indicatorColor = colorResource(id = R.color.extraligt_red),
                selectedIconColor = Color.Black,
                unselectedIconColor = Color.Gray
            )
        )
    }
}