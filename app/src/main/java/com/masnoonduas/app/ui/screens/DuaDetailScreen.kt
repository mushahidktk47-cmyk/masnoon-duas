package com.masnoonduas.app.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import com.masnoonduas.app.ui.components.AppIcons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masnoonduas.app.data.DuaItem
import com.masnoonduas.app.data.UserPreferences
import com.masnoonduas.app.ui.components.ArabicText
import com.masnoonduas.app.ui.components.UrduText
import com.masnoonduas.app.ui.theme.MasnoonTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DuaDetailScreen(
    dua: DuaItem?,
    preferences: UserPreferences,
    onBackClick: () -> Unit,
    onToggleFavourite: (String) -> Unit,
    onRecordRecentlyRead: (String) -> Unit,
    onArabicFontSizeChange: (Float) -> Unit,
    onUrduFontSizeChange: (Float) -> Unit
) {
    val context = LocalContext.current

    if (dua == null) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                TopAppBar(
                    title = { Text("Dua Detail") },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                                contentDescription = "Back"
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
                    text = "Dua not found.",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
        return
    }

    LaunchedEffect(dua.id) {
        onRecordRecentlyRead(dua.id)
    }

    val isFavourite = dua.id in preferences.favouriteIds
    val targetCount = dua.repeatCount.coerceAtLeast(1)
    var currentCount by remember(dua.id) { mutableIntStateOf(0) }

    val arabicSize = preferences.arabicFontSizeSp
    val urduSize = preferences.urduFontSizeSp
    // Generous line heights: ~2.0x for Arabic harakat, ~2.3x for Noto Nastaliq Urdu
    val arabicLineHeight = (arabicSize * 2.0f).sp
    val urduLineHeight = (urduSize * 2.3f).sp

    val formattedShareText = remember(dua) {
        buildString {
            appendLine(dua.titleEn)
            appendLine(dua.titleUr)
            appendLine()
            appendLine(dua.arabic)
            appendLine()
            if (dua.transliteration.isNotBlank()) {
                appendLine(dua.transliteration)
                appendLine()
            }
            appendLine(dua.urduTranslation)
            appendLine()
            appendLine(dua.englishTranslation)
            if (!dua.virtue.isNullOrBlank()) {
                appendLine()
                appendLine("Virtue: ${dua.virtue}")
            }
            appendLine()
            append("Reference: ${dua.reference}")
            if (dua.sourceUrl.isNotBlank()) {
                append("\n${dua.sourceUrl}")
            }
            append("\n\n— Masnoon Duas (Offline)")
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.background,
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = dua.categoryNameEn,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        UrduText(
                            text = dua.categoryNameUr,
                            fontSize = 12.sp,
                            lineHeight = 26.sp,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MasnoonTheme.colors.textSecondary
                        )
                    }

                    IconButton(onClick = { onToggleFavourite(dua.id) }) {
                        Icon(
                            imageVector = if (isFavourite) AppIcons.BookmarkFilled else AppIcons.BookmarkOutline,
                            contentDescription = if (isFavourite) "Remove favourite" else "Save favourite",
                            tint = if (isFavourite) MasnoonTheme.colors.gold else MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Titles & repeat badge
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = dua.titleEn,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f)
                        )
                        if (dua.repeatCount > 1) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MasnoonTheme.colors.goldTint
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = AppIcons.Repeat,
                                        contentDescription = null,
                                        tint = MasnoonTheme.colors.gold,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${dua.repeatCount} times",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MasnoonTheme.colors.gold
                                    )
                                }
                            }
                        }
                    }

                    UrduText(
                        text = dua.titleUr,
                        fontSize = 18.sp,
                        lineHeight = (18f * 2.3f).sp,
                        color = MasnoonTheme.colors.textSecondary
                    )
                }
            }

            // Font size quick bar (A- / A+)
            item {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MasnoonTheme.colors.border)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Text Size",
                            style = MaterialTheme.typography.labelMedium,
                            color = MasnoonTheme.colors.textSecondary
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(
                                onClick = {
                                    onArabicFontSizeChange((arabicSize - 2f).coerceAtLeast(18f))
                                    onUrduFontSizeChange((urduSize - 1f).coerceAtLeast(14f))
                                },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, MasnoonTheme.colors.border),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(34.dp)
                            ) {
                                Icon(
                                    imageVector = AppIcons.Minus,
                                    contentDescription = "Decrease font",
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Text("A", style = MaterialTheme.typography.labelMedium)
                            }
                            Text(
                                text = "${arabicSize.toInt()}sp",
                                style = MaterialTheme.typography.labelSmall,
                                color = MasnoonTheme.colors.textSecondary
                            )
                            OutlinedButton(
                                onClick = {
                                    onArabicFontSizeChange((arabicSize + 2f).coerceAtMost(40f))
                                    onUrduFontSizeChange((urduSize + 1f).coerceAtMost(30f))
                                },
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, MasnoonTheme.colors.border),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(34.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Add,
                                    contentDescription = "Increase font",
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Text("A", style = MaterialTheme.typography.titleSmall)
                            }
                        }
                    }
                }
            }

            // Arabic text card
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MasnoonTheme.colors.border)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 22.dp)
                    ) {
                        ArabicText(
                            text = dua.arabic,
                            fontSize = arabicSize.sp,
                            lineHeight = arabicLineHeight,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Transliteration
            if (preferences.showTransliteration && dua.transliteration.isNotBlank()) {
                item {
                    SectionCard(label = "TRANSLITERATION") {
                        Text(
                            text = dua.transliteration,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontStyle = FontStyle.Italic
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Urdu translation (RTL, generous 2.3x Nastaliq line height)
            item {
                SectionCard(label = "URDU TRANSLATION • اردو ترجمہ") {
                    UrduText(
                        text = dua.urduTranslation,
                        fontSize = urduSize.sp,
                        lineHeight = urduLineHeight,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // English translation
            if (preferences.showEnglishTranslation && dua.englishTranslation.isNotBlank()) {
                item {
                    SectionCard(label = "ENGLISH TRANSLATION") {
                        Text(
                            text = dua.englishTranslation,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Virtue (only shown when authentically provided and non-null)
            if (!dua.virtue.isNullOrBlank()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MasnoonTheme.colors.goldTint,
                        border = BorderStroke(1.dp, MasnoonTheme.colors.gold.copy(alpha = 0.4f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "VIRTUE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MasnoonTheme.colors.gold
                            )
                            Text(
                                text = dua.virtue,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Tap-to-count repeat counter
            item {
                val isCompleted = currentCount >= targetCount
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isCompleted) MasnoonTheme.colors.greenTint else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        1.dp,
                        if (isCompleted) MaterialTheme.colorScheme.primary else MasnoonTheme.colors.border
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = if (targetCount > 1) "REPEAT COUNTER" else "RECITATION COUNTER",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isCompleted) MaterialTheme.colorScheme.primary else MasnoonTheme.colors.textSecondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (targetCount > 1) "$currentCount / $targetCount" else "$currentCount",
                                style = MaterialTheme.typography.headlineMedium,
                                color = if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { currentCount = 0 }
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Refresh,
                                    contentDescription = "Reset counter",
                                    tint = MasnoonTheme.colors.textSecondary
                                )
                            }
                            Button(
                                onClick = {
                                    if (targetCount == 1 || currentCount < targetCount) {
                                        currentCount += 1
                                    }
                                },
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                Text(
                                    text = if (isCompleted && targetCount > 1) "Done" else "Tap +1",
                                    style = MaterialTheme.typography.titleSmall
                                )
                            }
                        }
                    }
                }
            }

            // Reference & Source URL
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MasnoonTheme.colors.border)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "SOURCE / REFERENCE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MasnoonTheme.colors.textSecondary
                            )
                            if (dua.verificationStatus != "verified") {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = dua.verificationStatus,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MasnoonTheme.colors.textSecondary,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Text(
                            text = dua.reference,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (dua.sourceUrl.isNotBlank()) {
                            HorizontalDivider(color = MasnoonTheme.colors.border)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        runCatching {
                                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(dua.sourceUrl))
                                            context.startActivity(intent)
                                        }.onFailure {
                                            Toast
                                                .makeText(context, "No browser app available", Toast.LENGTH_SHORT)
                                                .show()
                                        }
                                    }
                                    .padding(vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = dua.sourceUrl,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        textDecoration = TextDecoration.Underline
                                    ),
                                    color = MaterialTheme.colorScheme.primary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = AppIcons.OpenInNew,
                                    contentDescription = "Open source",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Action buttons row: Favourite, Copy, Share
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ActionPillButton(
                        label = if (isFavourite) "Saved" else "Save",
                        icon = if (isFavourite) AppIcons.BookmarkFilled else AppIcons.BookmarkOutline,
                        highlighted = isFavourite,
                        onClick = { onToggleFavourite(dua.id) },
                        modifier = Modifier.weight(1f)
                    )
                    ActionPillButton(
                        label = "Copy",
                        icon = AppIcons.Copy,
                        highlighted = false,
                        onClick = {
                            copyToClipboard(context, formattedShareText)
                            Toast.makeText(context, "Dua copied", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f)
                    )
                    ActionPillButton(
                        label = "Share",
                        icon = Icons.Outlined.Share,
                        highlighted = false,
                        onClick = { shareText(context, formattedShareText, dua.titleEn) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun SectionCard(
    label: String,
    content: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MasnoonTheme.colors.border)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MasnoonTheme.colors.textSecondary
            )
            content()
        }
    }
}

@Composable
private fun ActionPillButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    highlighted: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        color = if (highlighted) MasnoonTheme.colors.goldTint else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (highlighted) MasnoonTheme.colors.gold else MasnoonTheme.colors.border
        )
    ) {
        Box(
            modifier = Modifier.padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = if (highlighted) MasnoonTheme.colors.gold else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (highlighted) MasnoonTheme.colors.gold else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("Masnoon Dua", text))
}

private fun shareText(context: Context, text: String, title: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        putExtra(Intent.EXTRA_TEXT, text)
        putExtra(Intent.EXTRA_SUBJECT, title)
        type = "text/plain"
    }
    context.startActivity(Intent.createChooser(sendIntent, "Share Dua"))
}
