package com.masnoonduas.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import com.masnoonduas.app.ui.components.AppIcons
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masnoonduas.app.data.CategoryItem
import com.masnoonduas.app.data.DuaItem
import com.masnoonduas.app.ui.components.ArabicText
import com.masnoonduas.app.ui.components.CategoryGridCard
import com.masnoonduas.app.ui.components.UrduText
import com.masnoonduas.app.ui.theme.MasnoonTheme

@Composable
fun HomeScreen(
    duaOfTheDay: DuaItem?,
    categories: List<CategoryItem>,
    favouriteCount: Int,
    recentCount: Int,
    getDuaCount: (String) -> Int,
    onSearchClick: () -> Unit,
    onMorningClick: () -> Unit,
    onEveningClick: () -> Unit,
    onFavouritesClick: () -> Unit,
    onRecentlyReadClick: () -> Unit,
    onSeeAllCategoriesClick: () -> Unit,
    onCategoryClick: (String) -> Unit,
    onDuaClick: (String) -> Unit,
    onSettingsClick: () -> Unit
) {
    val previewCategories = categories.take(8)
    val categoryPairs = previewCategories.chunked(2)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Masnoon Duas",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Everyday Masnoon duas, offline",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MasnoonTheme.colors.textSecondary
                    )
                }
                IconButton(onClick = onSettingsClick) {
                    Icon(
                        imageVector = Icons.Outlined.Settings,
                        contentDescription = "Settings",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        // Search bar trigger
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onSearchClick),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MasnoonTheme.colors.border)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = null,
                        tint = MasnoonTheme.colors.textSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Search English, Urdu, or Arabic...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MasnoonTheme.colors.textSecondary
                    )
                }
            }
        }

        // Dua of the Day card
        if (duaOfTheDay != null) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onDuaClick(duaOfTheDay.id) },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MasnoonTheme.colors.gold
                            ) {
                                Text(
                                    text = "DUA OF THE DAY",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Text(
                                text = duaOfTheDay.reference,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        ArabicText(
                            text = duaOfTheDay.arabic,
                            fontSize = 22.sp,
                            lineHeight = 44.sp,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onPrimary
                        )

                        UrduText(
                            text = duaOfTheDay.urduTranslation,
                            fontSize = 14.sp,
                            lineHeight = 32.sp,
                            maxLines = 2,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.92f)
                        )

                        Text(
                            text = duaOfTheDay.englishTranslation,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.82f),
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Morning & Evening Adhkar quick buttons
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickActionButton(
                    title = "Morning Adhkar",
                    subtitle = "صبح کے اذکار",
                    icon = AppIcons.Sun,
                    onClick = onMorningClick,
                    modifier = Modifier.weight(1f)
                )
                QuickActionButton(
                    title = "Evening Adhkar",
                    subtitle = "شام کے اذکار",
                    icon = AppIcons.Moon,
                    onClick = onEveningClick,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Favourites & Recently Read shortcuts
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ShortcutTile(
                    label = "Favourites",
                    count = "$favouriteCount saved",
                    icon = AppIcons.BookmarkOutline,
                    onClick = onFavouritesClick,
                    modifier = Modifier.weight(1f)
                )
                ShortcutTile(
                    label = "Recently Read",
                    count = "$recentCount recent",
                    icon = AppIcons.History,
                    onClick = onRecentlyReadClick,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Categories header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Categories",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                TextButton(onClick = onSeeAllCategoriesClick) {
                    Text(
                        text = "See all (${categories.size})",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Categories 2-column grid
        items(categoryPairs.size) { rowIndex ->
            val pair = categoryPairs[rowIndex]
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { category ->
                    CategoryGridCard(
                        category = category,
                        duaCount = getDuaCount(category.id),
                        onClick = { onCategoryClick(category.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }
        }
    }
}

@Composable
private fun QuickActionButton(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = MasnoonTheme.colors.goldTint,
        border = BorderStroke(1.dp, MasnoonTheme.colors.gold.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MasnoonTheme.colors.gold,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            UrduText(
                text = subtitle,
                fontSize = 13.sp,
                lineHeight = 33.sp,
                maxLines = 2,
                color = MasnoonTheme.colors.textSecondary
            )
        }
    }
}

@Composable
private fun ShortcutTile(
    label: String,
    count: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MasnoonTheme.colors.border)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1
                )
                Text(
                    text = count,
                    style = MaterialTheme.typography.labelSmall,
                    color = MasnoonTheme.colors.textSecondary,
                    maxLines = 1
                )
            }
        }
    }
}
