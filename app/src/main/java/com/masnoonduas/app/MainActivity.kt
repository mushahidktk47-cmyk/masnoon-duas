package com.masnoonduas.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.masnoonduas.app.data.ThemeMode
import com.masnoonduas.app.ui.MainViewModel
import com.masnoonduas.app.ui.screens.AboutScreen
import com.masnoonduas.app.ui.screens.CategoriesScreen
import com.masnoonduas.app.ui.screens.DuaDetailScreen
import com.masnoonduas.app.ui.screens.DuaListScreen
import com.masnoonduas.app.ui.screens.FavouritesScreen
import com.masnoonduas.app.ui.screens.HomeScreen
import com.masnoonduas.app.ui.screens.SearchScreen
import com.masnoonduas.app.ui.screens.SettingsScreen
import com.masnoonduas.app.ui.screens.SplashScreen
import com.masnoonduas.app.ui.theme.MasnoonDuasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        enableEdgeToEdge()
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
    const val ABOUT = "about"

    fun duaList(categoryId: String) = "category/$categoryId"
    fun duaDetail(duaId: String) = "dua/$duaId"
}

@Composable
private fun MasnoonDuasApp(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val prefs by viewModel.userPreferences.collectAsState()

    val openDua: (String) -> Unit = { id ->
        viewModel.recordRecentlyRead(id)
        navController.navigate(Routes.duaDetail(id))
    }

    val validRecentDuas = prefs.recentIds.mapNotNull { viewModel.getDuaById(it) }
    val validFavDuas = prefs.favouriteIds.mapNotNull { viewModel.getDuaById(it) }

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
                favouriteCount = validFavDuas.size,
                recentCount = validRecentDuas.size,
                getDuaCount = viewModel::getDuaCount,
                onSearchClick = { navController.navigate(Routes.SEARCH) },
                onMorningClick = { navController.navigate(Routes.duaList("morning_adhkar")) },
                onEveningClick = { navController.navigate(Routes.duaList("evening_adhkar")) },
                onFavouritesClick = { navController.navigate(Routes.FAVOURITES) },
                onRecentlyReadClick = { navController.navigate(Routes.RECENT) },
                onSeeAllCategoriesClick = { navController.navigate(Routes.CATEGORIES) },
                onCategoryClick = { id -> navController.navigate(Routes.duaList(id)) },
                onDuaClick = openDua,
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
                onDuaClick = openDua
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
                onDuaClick = openDua
            )
        }

        composable(Routes.FAVOURITES) {
            FavouritesScreen(
                title = "Favourites",
                emptyTitle = "No favourites saved yet",
                emptySubtitle = "Tap Save on any dua to keep it here for quick offline reading.",
                duas = validFavDuas,
                showRemoveButton = true,
                onBackClick = { navController.popBackStack() },
                onDuaClick = openDua,
                onRemoveFavourite = viewModel::toggleFavourite
            )
        }

        composable(Routes.RECENT) {
            FavouritesScreen(
                title = "Recently Read",
                emptyTitle = "No recently read duas yet",
                emptySubtitle = "Duas you open will appear here automatically offline.",
                duas = validRecentDuas,
                showRemoveButton = false,
                onBackClick = { navController.popBackStack() },
                onDuaClick = openDua
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                preferences = prefs,
                onBackClick = { navController.popBackStack() },
                onThemeModeChange = viewModel::setThemeMode,
                onArabicFontSizeChange = viewModel::setArabicFontSize,
                onUrduFontSizeChange = viewModel::setUrduFontSize,
                onShowTransliterationChange = viewModel::setShowTransliteration,
                onShowEnglishChange = viewModel::setShowEnglishTranslation,
                onDailyReminderEnabledChange = viewModel::setDailyReminderEnabled,
                onReminderTimeChange = viewModel::setReminderTime,
                onAboutClick = { navController.navigate(Routes.ABOUT) }
            )
        }

        composable(Routes.ABOUT) {
            AboutScreen(
                totalDuas = viewModel.allDuas.size,
                totalCategories = viewModel.categories.size,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
