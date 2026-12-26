package com.masnoonduas.app.data

import kotlinx.serialization.Serializable

@Serializable
data class CategoriesFile(
    val version: Int = 1,
    val categories: List<CategoryItem> = emptyList()
)

@Serializable
data class CategoryItem(
    val id: String,
    val nameEn: String,
    val nameUr: String,
    val icon: String = "menu_book"
)

@Serializable
data class DuasFile(
    val version: Int = 1,
    val note: String? = null,
    val duas: List<DuaItem> = emptyList()
)

@Serializable
data class DuaItem(
    val id: String,
    val categoryId: String,
    val category: String = "",
    val categoryNameEn: String,
    val categoryNameUr: String,
    val titleEn: String,
    val titleUr: String,
    val arabic: String,
    val arabicPreview: String,
    val transliteration: String,
    val urduTranslation: String,
    val englishTranslation: String,
    val repeatCount: Int = 1,
    val virtue: String? = null,
    val reference: String,
    val sourceUrl: String = "",
    val verificationStatus: String = "needs verification",
    val keywords: List<String> = emptyList()
)

enum class ThemeMode {
    SYSTEM, LIGHT, DARK
}

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val arabicFontSizeSp: Float = 26f,
    val urduFontSizeSp: Float = 18f,
    val showTransliteration: Boolean = true,
    val showEnglishTranslation: Boolean = true,
    val dailyReminderEnabled: Boolean = false,
    val reminderHour: Int = 6,
    val reminderMinute: Int = 30,
    val favouriteIds: Set<String> = emptySet(),
    val recentIds: List<String> = emptyList()
)
