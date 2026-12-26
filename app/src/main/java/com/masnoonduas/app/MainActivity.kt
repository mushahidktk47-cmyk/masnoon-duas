package com.masnoonduas.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.masnoonduas.app.data.ThemeMode
import com.masnoonduas.app.ui.MainViewModel
import com.masnoonduas.app.ui.screens.CategoriesScreen
import com.masnoonduas.app.ui.screens.DuaDetailScreen
import com.masnoonduas.app.ui.screens.DuaListScreen
import com.masnoonduas.app.ui.screens.FavouritesScreen
import com.masnoonduas.app.ui.screens.HomeScreen
import com.masnoonduas.app.ui.screens.SearchScreen
import com.masnoonduas.app.ui.screens.SplashScreen
import com.masnoonduas.app.ui.theme.MasnoonDuasTheme
import com.masnoonduas.app.ui.theme.MasnoonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        setContent {
            val viewModel: MainViewModel = viewModel()
            val prefs by viewModel.userPreferences.collectAsState()

            val useDarkTheme = when (prefs.themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            MasnoonDuasTheme(darkTheme = useDarkTheme) {
                MasnoonDuasApp(viewModel = viewModel)
            }
        }
    }
}

private object Routes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val CATEGORIES = "categories"
    const val DUA_LIST = "category/{categoryId}"
    const val DUA_DETAIL = "dua/{duaId}"
    const val SEARCH = "search"
    const val FAVOURITES = "favourites"
    const val RECENT = "recent"
    const val SETTINGS = "settings"

    fun duaList(categoryId: String) = "category/$categoryId"
    fun duaDetail(duaId: String) = "dua/$duaId"
}

@Composable
private fun MasnoonDuasApp(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val prefs by viewModel.userPreferences.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                duaOfTheDay = viewModel.duaOfTheDay,
                categories = viewModel.categories,
                favouriteCount = prefs.favouriteIds.size,
                recentCount = prefs.recentIds.size,
                getDuaCount = viewModel::getDuaCount,
                onSearchClick = { navController.navigate(Routes.SEARCH) },
                onMorningClick = { navController.navigate(Routes.duaList("morning_adhkar")) },
                onEveningClick = { navController.navigate(Routes.duaList("evening_adhkar")) },
                onFavouritesClick = { navController.navigate(Routes.FAVOURITES) },
                onRecentlyReadClick = { navController.navigate(Routes.RECENT) },
                onSeeAllCategoriesClick = { navController.navigate(Routes.CATEGORIES) },
                onCategoryClick = { id -> navController.navigate(Routes.duaList(id)) },
                onDuaClick = { id -> navController.navigate(Routes.duaDetail(id)) },
                onSettingsClick = { navController.navigate(Routes.SETTINGS) }
            )
        }

        composable(Routes.CATEGORIES) {
            CategoriesScreen(
                categories = viewModel.categories,
                getDuaCount = viewModel::getDuaCount,
                onBackClick = { navController.popBackStack() },
                onCategoryClick = { id -> navController.navigate(Routes.duaList(id)) }
            )
        }

        composable(
            route = Routes.DUA_LIST,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { entry ->
            val categoryId = entry.arguments?.getString("categoryId").orEmpty()
            DuaListScreen(
                category = viewModel.getCategoryById(categoryId),
                duas = viewModel.getDuasByCategory(categoryId),
                onBackClick = { navController.popBackStack() },
                onDuaClick = { id -> navController.navigate(Routes.duaDetail(id)) }
            )
        }

        composable(
            route = Routes.DUA_DETAIL,
            arguments = listOf(navArgument("duaId") { type = NavType.StringType })
        ) { entry ->
            val duaId = entry.arguments?.getString("duaId").orEmpty()
            DuaDetailScreen(
                dua = viewModel.getDuaById(duaId),
                preferences = prefs,
                onBackClick = { navController.popBackStack() },
                onToggleFavourite = viewModel::toggleFavourite,
                onRecordRecentlyRead = viewModel::recordRecentlyRead,
                onArabicFontSizeChange = viewModel::setArabicFontSize,
                onUrduFontSizeChange = viewModel::setUrduFontSize
            )
        }

        composable(Routes.SEARCH) {
            SearchScreen(
                searchDuas = viewModel::searchDuas,
                onBackClick = { navController.popBackStack() },
                onDuaClick = { id -> navController.navigate(Routes.duaDetail(id)) }
            )
        }

        composable(Routes.FAVOURITES) {
            val favDuas = prefs.favouriteIds.mapNotNull { viewModel.getDuaById(it) }
            FavouritesScreen(
                title = "Favourites",
                emptyTitle = "No favourites saved yet",
                emptySubtitle = "Tap Save on any dua to keep it here for quick offline reading.",
                duas = favDuas,
                showRemoveButton = true,
                onBackClick = { navController.popBackStack() },
                onDuaClick = { id -> navController.navigate(Routes.duaDetail(id)) },
                onRemoveFavourite = viewModel::toggleFavourite
            )
        }

        composable(Routes.RECENT) {
            val recentDuas = prefs.recentIds.mapNotNull { viewModel.getDuaById(it) }
            FavouritesScreen(
                title = "Recently Read",
                emptyTitle = "No recently read duas yet",
                emptySubtitle = "Duas you open will appear here automatically offline.",
                duas = recentDuas,
                showRemoveButton = false,
                onBackClick = { navController.popBackStack() },
                onDuaClick = { id -> navController.navigate(Routes.duaDetail(id)) }
            )
        }

        composable(Routes.SETTINGS) {
            NextStepPlaceholderScreen(
                title = "Settings",
                message = "Theme toggle, Arabic/Urdu font size sliders, translation toggles, optional Daily Reminder (OFF by default), and About screen are queued for the next build step.",
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NextStepPlaceholderScreen(
    title: String,
    message: String,
    onBackClick: () -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Next Step",
                style = MaterialTheme.typography.labelMedium,
                color = MasnoonTheme.colors.gold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MasnoonTheme.colors.textSecondary
            )
        }
    }
}
