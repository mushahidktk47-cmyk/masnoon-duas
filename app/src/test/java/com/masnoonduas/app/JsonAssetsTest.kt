package com.masnoonduas.app

import com.masnoonduas.app.data.CategoriesFile
import com.masnoonduas.app.data.DuasFile
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class JsonAssetsTest {

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun categoriesJson_hasExactly24UniqueCategories() {
        val file = File("src/main/assets/categories.json")
        assertTrue("categories.json must exist", file.exists())
        val parsed = json.decodeFromString<CategoriesFile>(file.readText())
        assertEquals("Must have exactly 24 categories", 24, parsed.categories.size)
        assertEquals("Category IDs must be unique", 24, parsed.categories.map { it.id }.toSet().size)
        parsed.categories.forEach { cat ->
            assertTrue("Missing nameEn for ${cat.id}", cat.nameEn.isNotBlank())
            assertTrue("Missing nameUr for ${cat.id}", cat.nameUr.isNotBlank())
        }
    }

    @Test
    fun duasJson_hasExactly60VerifiedDuasWithValidFieldsAndCategories() {
        val categories = json.decodeFromString<CategoriesFile>(
            File("src/main/assets/categories.json").readText()
        ).categories
        val categoryIds = categories.map { it.id }.toSet()

        val file = File("src/main/assets/duas.json")
        assertTrue("duas.json must exist", file.exists())
        val parsed = json.decodeFromString<DuasFile>(file.readText())

        assertEquals("Must have exactly 60 duas", 60, parsed.duas.size)
        assertEquals("Dua IDs must be unique", 60, parsed.duas.map { it.id }.toSet().size)

        parsed.duas.forEach { dua ->
            assertTrue("Unknown categoryId '${dua.categoryId}' in ${dua.id}", dua.categoryId in categoryIds)
            assertTrue("Empty titleEn in ${dua.id}", dua.titleEn.isNotBlank())
            assertTrue("Empty titleUr in ${dua.id}", dua.titleUr.isNotBlank())
            assertTrue("Empty arabic in ${dua.id}", dua.arabic.isNotBlank())
            assertTrue("Empty urduTranslation in ${dua.id}", dua.urduTranslation.isNotBlank())
            assertTrue("Empty englishTranslation in ${dua.id}", dua.englishTranslation.isNotBlank())
            assertTrue("Empty reference in ${dua.id}", dua.reference.isNotBlank())
            assertTrue("repeatCount must be >= 1 in ${dua.id}", dua.repeatCount >= 1)
            assertEquals("Expected verified status for ${dua.id}", "verified", dua.verificationStatus)
        }

        // Dynamic category counts calculated from duas.json must cover all 24 categories and sum to 60
        val countsByCategory = categoryIds.associateWith { id ->
            parsed.duas.count { it.categoryId == id }
        }
        assertEquals("Counts must sum to 60", 60, countsByCategory.values.sum())
        countsByCategory.forEach { (id, count) ->
            assertTrue("Category '$id' should have at least 1 dua", count >= 1)
        }
    }
}
