package com.masnoonduas.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.masnoonduas.app.data.CategoryItem
import com.masnoonduas.app.data.DuaItem
import com.masnoonduas.app.data.DuaRepository
import com.masnoonduas.app.data.PreferencesRepository
import com.masnoonduas.app.data.ThemeMode
import com.masnoonduas.app.data.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val duaRepository = DuaRepository(application)
    private val prefsRepository = PreferencesRepository(application)

    val categories: List<CategoryItem> = duaRepository.getCategories()
    val allDuas: List<DuaItem> = duaRepository.getAllDuas()
    val duaOfTheDay: DuaItem? = duaRepository.getDuaOfTheDay()

    val userPreferences: StateFlow<UserPreferences> = prefsRepository.preferences.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = UserPreferences()
    )

    fun getDuasByCategory(categoryId: String): List<DuaItem> =
        duaRepository.getDuasByCategory(categoryId)

    fun getCategoryById(categoryId: String): CategoryItem? =
        duaRepository.getCategoryById(categoryId)

    fun getDuaById(duaId: String): DuaItem? =
        duaRepository.getDuaById(duaId)

    fun getDuaCount(categoryId: String): Int =
        duaRepository.getDuaCountForCategory(categoryId)

    fun searchDuas(query: String): List<DuaItem> =
        duaRepository.search(query)

    fun toggleFavourite(duaId: String) {
        viewModelScope.launch { prefsRepository.toggleFavourite(duaId) }
    }

    fun recordRecentlyRead(duaId: String) {
        viewModelScope.launch { prefsRepository.addRecentlyRead(duaId) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { prefsRepository.setThemeMode(mode) }
    }

    fun setArabicFontSize(sizeSp: Float) {
        viewModelScope.launch { prefsRepository.setArabicFontSize(sizeSp) }
    }

    fun setUrduFontSize(sizeSp: Float) {
        viewModelScope.launch { prefsRepository.setUrduFontSize(sizeSp) }
    }

    fun setShowTransliteration(show: Boolean) {
        viewModelScope.launch { prefsRepository.setShowTransliteration(show) }
    }

    fun setShowEnglishTranslation(show: Boolean) {
        viewModelScope.launch { prefsRepository.setShowEnglishTranslation(show) }
    }

    fun setDailyReminderEnabled(enabled: Boolean) {
        viewModelScope.launch { prefsRepository.setDailyReminderEnabled(enabled) }
    }

    fun setReminderTime(hour: Int, minute: Int) {
        viewModelScope.launch { prefsRepository.setReminderTime(hour, minute) }
    }
}
