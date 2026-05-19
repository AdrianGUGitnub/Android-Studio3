package com.example.news

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.news.data.DataStoreManager
import com.example.news.navigation.AppNavigation
import com.example.news.navigation.NewsDestinations.NEWS_DETAIL

private const val INITIAL_VALUE = 0
private const val SEEKER = ""
private const val ITEM_ONE = 1

@Preview(showBackground = true, showSystemUi = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val context = LocalContext.current
    val dataStoreManager = remember { DataStoreManager(context) }
    val factory = InterestViewModelFactory(dataStoreManager)
    val interestViewModel: InterestViewModel = viewModel(factory = factory)
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    var selectedItem by remember { mutableIntStateOf(INITIAL_VALUE) }
    var isSearchActive by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf(SEEKER) }
    val focusRequester = remember { FocusRequester() }
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val isDetailScreen = currentRoute?.contains(NEWS_DETAIL) == true
    Row(modifier = Modifier.fillMaxSize()) {
        if (isLandscape) {
            NewsNavigationRail(
                selectedItem = selectedItem,
                onItemSelected = { selectedItem = it }
            )
        }
        Scaffold(
            topBar = {
                if (!isLandscape || selectedItem == ITEM_ONE) {
                    NewsTopBar(
                        isSearchActive = isSearchActive,
                        searchQuery = searchQuery,
                        onQueryChange = { searchQuery = it },
                        onSearchIconClick = { isSearchActive = true },
                        onCloseSearch = {
                            isSearchActive = false
                            searchQuery = SEEKER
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
                interestViewModel = interestViewModel,
                onQueryChange = { searchQuery = it },
                selectedItem = selectedItem,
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
            TopBarTitle(
                isDetailScreen = isDetailScreen,
                isLandscape = isLandscape,
                selectedItem = selectedItem,
                isSearchActive = isSearchActive,
                searchQuery = searchQuery,
                onQueryChange = onQueryChange,
                onCloseSearch = onCloseSearch,
                focusRequester = focusRequester
            )
        },
        navigationIcon = {
            TopBarNavigationIcon(
                isDetailScreen = isDetailScreen,
                isLandscape = isLandscape,
                isSearchActive = isSearchActive,
                onBackClick = { navController.popBackStack() }
            )
        },
        actions = {
            TopBarActions(
                selectedItem = selectedItem,
                isSearchActive = isSearchActive,
                isLandscape = isLandscape,
                isDetailScreen = isDetailScreen,
                onSearchIconClick = onSearchIconClick
            )
        }
    )
}
@Composable
private fun TopBarTitle(
    isDetailScreen: Boolean,
    isLandscape: Boolean,
    selectedItem: Int,
    isSearchActive: Boolean,
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    onCloseSearch: () -> Unit,
    focusRequester: FocusRequester
) {
    when {
        isDetailScreen && !isLandscape -> {
            Text(text = stringResource(id = R.string.android))
        }
        selectedItem == ITEM_ONE -> {
            Text(text = stringResource(id = R.string.nav_interests))
        }
        isSearchActive -> {
            SearchField(
                searchQuery = searchQuery,
                onQueryChange = onQueryChange,
                onCloseSearch = onCloseSearch,
                focusRequester = focusRequester
            )
        }
        else -> {
            Text(text = stringResource(id = R.string.title_name))
        }
    }
}
@Composable
private fun SearchField(
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    onCloseSearch: () -> Unit,
    focusRequester: FocusRequester
) {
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
        textStyle = TextStyle(
            fontSize = 18.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.LightGray.copy(alpha = 0.3f),
            unfocusedContainerColor = Color.LightGray.copy(alpha = 0.3f),
            focusedIndicatorColor = Color.Gray,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = Color.Black
        )
    )
    LaunchedEffect(Unit) { focusRequester.requestFocus() }
}
@Composable
private fun TopBarNavigationIcon(
    isDetailScreen: Boolean,
    isLandscape: Boolean,
    isSearchActive: Boolean,
    onBackClick: () -> Unit
) {
    if (isDetailScreen && !isLandscape) {
        IconButton(onClick = onBackClick) {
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
}
@Composable
private fun TopBarActions(
    selectedItem: Int,
    isSearchActive: Boolean,
    isLandscape: Boolean,
    isDetailScreen: Boolean,
    onSearchIconClick: () -> Unit
) {
    if (selectedItem == INITIAL_VALUE && !isSearchActive && !isLandscape && !isDetailScreen) {
        IconButton(onClick = onSearchIconClick) {
            Icon(
                painter = painterResource(id = R.drawable.search),
                contentDescription = null,
                tint = Color.Unspecified
            )
        }
    }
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
            selected = selectedItem == INITIAL_VALUE,
            onClick = { onItemSelected(INITIAL_VALUE) },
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
            selected = selectedItem == ITEM_ONE,
            onClick = { onItemSelected(ITEM_ONE) },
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
@Composable
fun NewsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val darkColors = darkColorScheme(
        primary = colorResource(id = R.color.ligt_red),
        onPrimary = colorResource(id = R.color.white),
        surface = colorResource(id = R.color.light_black),
        onSurface = colorResource(id = R.color.white),
        background = colorResource(id = R.color.light_black),
        onBackground = colorResource(id = R.color.white)
    )
    val lightColors = lightColorScheme(
        primary = colorResource(id = R.color.ligt_red),
        onPrimary = colorResource(id = R.color.white),
        surface = colorResource(id = R.color.white),
        onSurface = colorResource(id = R.color.black),
        background = colorResource(id = R.color.white),
        onBackground = colorResource(id = R.color.black)
    )
    val colors = if (darkTheme) darkColors else lightColors
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
class InterestViewModelFactory(private val manager: DataStoreManager) : ViewModelProvider.Factory {
    private val errorMessage = "Unknown ViewModel class"
    override fun <ExpectedViewModel : ViewModel> create(modelClass: Class<ExpectedViewModel>): ExpectedViewModel {
        if (modelClass.isAssignableFrom(InterestViewModel::class.java)) {
            return InterestViewModel(manager) as ExpectedViewModel
        }
        throw IllegalArgumentException(errorMessage)
    }
}