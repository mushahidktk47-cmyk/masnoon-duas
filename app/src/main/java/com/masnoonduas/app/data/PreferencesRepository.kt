package com.masnoonduas.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "masnoon_prefs")

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val ARABIC_FONT_SIZE = floatPreferencesKey("arabic_font_size")
        val URDU_FONT_SIZE = floatPreferencesKey("urdu_font_size")
        val SHOW_TRANSLITERATION = booleanPreferencesKey("show_transliteration")
        val SHOW_ENGLISH = booleanPreferencesKey("show_english_translation")
        val REMINDER_ENABLED = booleanPreferencesKey("daily_reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val FAVOURITE_IDS = stringSetPreferencesKey("favourite_ids")
        val RECENT_IDS = stringPreferencesKey("recent_ids")
    }

    val preferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val mode = prefs[Keys.THEME_MODE]?.let {
            runCatching { ThemeMode.valueOf(it) }.getOrDefault(ThemeMode.SYSTEM)
        } ?: ThemeMode.SYSTEM

        val recentList = prefs[Keys.RECENT_IDS]
            ?.split(",")
            ?.filter { it.isNotBlank() }
            ?: emptyList()

        UserPreferences(
            themeMode = mode,
            arabicFontSizeSp = prefs[Keys.ARABIC_FONT_SIZE] ?: 26f,
            urduFontSizeSp = prefs[Keys.URDU_FONT_SIZE] ?: 18f,
            showTransliteration = prefs[Keys.SHOW_TRANSLITERATION] ?: true,
            showEnglishTranslation = prefs[Keys.SHOW_ENGLISH] ?: true,
            // Daily reminder is OFF by default.
            dailyReminderEnabled = prefs[Keys.REMINDER_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 6,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 30,
            favouriteIds = prefs[Keys.FAVOURITE_IDS] ?: emptySet(),
            recentIds = recentList
        )
    }

    suspend fun toggleFavourite(duaId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.FAVOURITE_IDS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(duaId)) {
                current.remove(duaId)
            }
            prefs[Keys.FAVOURITE_IDS] = current
        }
    }

    suspend fun addRecentlyRead(duaId: String) {
        if (duaId.isBlank()) return
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.RECENT_IDS]
                ?.split(",")
                ?.filter { it.isNotBlank() }
                ?: emptyList()
            val updated = mergeRecentIds(current, duaId)
            prefs[Keys.RECENT_IDS] = updated.joinToString(",")
        }
    }

    companion object {
        fun mergeRecentIds(existing: List<String>, newId: String, maxSize: Int = 10): List<String> {
            val trimmed = newId.trim()
            if (trimmed.isEmpty()) return existing.take(maxSize)
            return buildList {
                add(trimmed)
                existing.forEach { id ->
                    val clean = id.trim()
                    if (clean.isNotEmpty() && clean != trimmed) {
                        add(clean)
                    }
                }
            }.take(maxSize)
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setArabicFontSize(sizeSp: Float) {
        context.dataStore.edit { it[Keys.ARABIC_FONT_SIZE] = sizeSp.coerceIn(18f, 40f) }
    }

    suspend fun setUrduFontSize(sizeSp: Float) {
        context.dataStore.edit { it[Keys.URDU_FONT_SIZE] = sizeSp.coerceIn(14f, 30f) }
    }

    suspend fun setShowTransliteration(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_TRANSLITERATION] = show }
    }

    suspend fun setShowEnglishTranslation(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_ENGLISH] = show }
    }

    suspend fun setDailyReminderEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.REMINDER_ENABLED] = enabled }
    }

    suspend fun setReminderTime(hour: Int, minute: Int) {
        context.dataStore.edit {
            it[Keys.REMINDER_HOUR] = hour
            it[Keys.REMINDER_MINUTE] = minute
        }
    }
}
