package com.masnoonduas.app

import com.masnoonduas.app.data.PreferencesRepository
import com.masnoonduas.app.data.UserPreferences
import com.masnoonduas.app.reminder.DailyReminderScheduler
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class PreferencesLogicTest {

    @Test
    fun dailyReminder_isOffByDefault() {
        val defaults = UserPreferences()
        assertFalse("Daily reminder must be OFF by default", defaults.dailyReminderEnabled)
    }

    @Test
    fun mergeRecentIds_putsMostRecentFirstWithoutDuplicates() {
        val first = PreferencesRepository.mergeRecentIds(emptyList(), "dua_1")
        assertEquals(listOf("dua_1"), first)

        val second = PreferencesRepository.mergeRecentIds(first, "dua_2")
        assertEquals(listOf("dua_2", "dua_1"), second)

        val third = PreferencesRepository.mergeRecentIds(second, "dua_1")
        assertEquals(listOf("dua_1", "dua_2"), third)
    }

    @Test
    fun mergeRecentIds_capsAtMaxSize() {
        val existing = (1..12).map { "dua_$it" }
        val result = PreferencesRepository.mergeRecentIds(existing, "dua_new", maxSize = 10)
        assertEquals(10, result.size)
        assertEquals("dua_new", result.first())
    }

    @Test
    fun formatTime_formatsAmPmProperly() {
        assertEquals("12:05 AM", DailyReminderScheduler.formatTime(0, 5))
        assertEquals("6:30 AM", DailyReminderScheduler.formatTime(6, 30))
        assertEquals("12:00 PM", DailyReminderScheduler.formatTime(12, 0))
        assertEquals("9:45 PM", DailyReminderScheduler.formatTime(21, 45))
    }
}
