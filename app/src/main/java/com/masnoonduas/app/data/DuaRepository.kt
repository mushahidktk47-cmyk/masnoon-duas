package com.masnoonduas.app.data

import android.content.Context
import kotlinx.serialization.json.Json
import java.util.Calendar

class DuaRepository(private val context: Context) {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private var cachedCategories: List<CategoryItem>? = null
    private var cachedDuas: List<DuaItem>? = null

    fun getCategories(): List<CategoryItem> {
        cachedCategories?.let { return it }
        val text = context.assets.open("categories.json").bufferedReader().use { it.readText() }
        val parsed = json.decodeFromString<CategoriesFile>(text).categories
        cachedCategories = parsed
        return parsed
    }

    fun getAllDuas(): List<DuaItem> {
        cachedDuas?.let { return it }
        val text = context.assets.open("duas.json").bufferedReader().use { it.readText() }
        val parsed = json.decodeFromString<DuasFile>(text).duas
        cachedDuas = parsed
        return parsed
    }

    fun getDuasByCategory(categoryId: String): List<DuaItem> =
        getAllDuas().filter { it.categoryId == categoryId }

    fun getDuaById(id: String): DuaItem? =
        getAllDuas().find { it.id == id }

    fun getCategoryById(id: String): CategoryItem? =
        getCategories().find { it.id == id }

    fun getDuaCountForCategory(categoryId: String): Int =
        getAllDuas().count { it.categoryId == categoryId }

    /**
     * Picks one Dua deterministically based on the current day of year.
     * Works 100% offline.
     */
    fun getDuaOfTheDay(): DuaItem? {
        val duas = getAllDuas()
        if (duas.isEmpty()) return null
        val calendar = Calendar.getInstance()
        val daySeed = calendar.get(Calendar.YEAR) * 366 + calendar.get(Calendar.DAY_OF_YEAR)
        return duas[daySeed % duas.size]
    }

    fun search(query: String): List<DuaItem> {
        val trimmed = query.trim().lowercase()
        if (trimmed.isEmpty()) return getAllDuas()
        return getAllDuas().filter { dua ->
            dua.titleEn.lowercase().contains(trimmed) ||
                dua.titleUr.contains(trimmed) ||
                dua.arabic.contains(trimmed) ||
                dua.transliteration.lowercase().contains(trimmed) ||
                dua.categoryNameEn.lowercase().contains(trimmed) ||
                dua.categoryNameUr.contains(trimmed) ||
                dua.keywords.any { it.lowercase().contains(trimmed) }
        }
    }
}
