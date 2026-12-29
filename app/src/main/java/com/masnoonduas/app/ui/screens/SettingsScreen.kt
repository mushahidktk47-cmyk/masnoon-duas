package com.masnoonduas.app.ui.screens

import android.Manifest
import android.app.TimePickerDialog
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masnoonduas.app.data.ThemeMode
import com.masnoonduas.app.data.UserPreferences
import com.masnoonduas.app.reminder.DailyReminderScheduler
import com.masnoonduas.app.ui.components.AppIcons
import com.masnoonduas.app.ui.components.ArabicText
import com.masnoonduas.app.ui.components.UrduText
import com.masnoonduas.app.ui.theme.MasnoonTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    preferences: UserPreferences,
    onBackClick: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onArabicFontSizeChange: (Float) -> Unit,
    onUrduFontSizeChange: (Float) -> Unit,
    onShowTransliterationChange: (Boolean) -> Unit,
    onShowEnglishChange: (Boolean) -> Unit,
    onDailyReminderEnabledChange: (Boolean) -> Unit,
    onReminderTimeChange: (Int, Int) -> Unit,
    onAboutClick: () -> Unit
) {
    val context = LocalContext.current
    var permissionDeniedMessage by remember { mutableStateOf<String?>(null) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            permissionDeniedMessage = null
            onDailyReminderEnabledChange(true)
            DailyReminderScheduler.schedule(
                context,
                preferences.reminderHour,
                preferences.reminderMinute
            )
            Toast.makeText(
                context,
                "Daily reminder set for ${DailyReminderScheduler.formatTime(preferences.reminderHour, preferences.reminderMinute)}",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            onDailyReminderEnabledChange(false)
            permissionDeniedMessage = "Notifications are blocked. To enable the daily reminder, allow notifications for Masnoon Duas in your phone's App Settings."
            Toast.makeText(
                context,
                "Notification permission denied. Daily reminder stays off.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Settings",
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Theme mode
            item {
                SettingsCard(title = "APPEARANCE") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ThemeMode.entries.forEach { mode ->
                            val selected = preferences.themeMode == mode
                            val label = when (mode) {
                                ThemeMode.SYSTEM -> "System"
                                ThemeMode.LIGHT -> "Light"
                                ThemeMode.DARK -> "Dark"
                            }
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onThemeModeChange(mode) },
                                shape = RoundedCornerShape(8.dp),
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(
                                    1.dp,
                                    if (selected) MaterialTheme.colorScheme.primary else MasnoonTheme.colors.border
                                )
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Font sizes with live preview
            item {
                SettingsCard(title = "FONT SIZES") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Arabic font size",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${preferences.arabicFontSizeSp.toInt()} sp",
                            style = MaterialTheme.typography.labelSmall,
                            color = MasnoonTheme.colors.textSecondary
                        )
                    }
                    Slider(
                        value = preferences.arabicFontSizeSp,
                        onValueChange = onArabicFontSizeChange,
                        valueRange = 18f..40f,
                        colors = SliderDefaults.colors(
                            thumbColor = MaterialTheme.colorScheme.primary,
                            activeTrackColor = MaterialTheme.colorScheme.primary
                        )
                    )
                    ArabicText(
                        text = "بِسْمِ اللَّهِ",
                        fontSize = preferences.arabicFontSizeSp.sp,
                        lineHeight = (preferences.arabicFontSizeSp * 2.0f).sp,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.primary
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 10.dp),
                        color = MasnoonTheme.colors.border
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Urdu font size",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${preferences.urduFontSizeSp.toInt()} sp",
                            style = MaterialTheme.typography.labelSmall,
                            color = MasnoonTheme.colors.textSecondary
                        )
                    }
                    Slider(
                        value = preferences.urduFontSizeSp,
                        onValueChange = onUrduFontSizeChange,
                        valueRange = 14f..30f,
                        colors = SliderDefaults.colors(
                            thumbColor = MaterialTheme.colorScheme.primary,
                            activeTrackColor = MaterialTheme.colorScheme.primary
                        )
                    )
                    UrduText(
                        text = "اللہ کے نام سے شروع",
                        fontSize = preferences.urduFontSizeSp.sp,
                        lineHeight = (preferences.urduFontSizeSp * 2.5f).sp,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Reading display toggles
            item {
                SettingsCard(title = "READING DISPLAY") {
                    ToggleRow(
                        title = "Show transliteration",
                        subtitle = "Roman pronunciation below Arabic",
                        checked = preferences.showTransliteration,
                        onCheckedChange = onShowTransliterationChange
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = MasnoonTheme.colors.border
                    )
                    ToggleRow(
                        title = "Show English translation",
                        subtitle = "Keep Urdu translation always visible",
                        checked = preferences.showEnglishTranslation,
                        onCheckedChange = onShowEnglishChange
                    )
                }
            }

            // Daily reminder (OFF by default)
            item {
                SettingsCard(title = "DAILY REMINDER (OFFLINE)") {
                    ToggleRow(
                        title = "Daily Dua of the Day",
                        subtitle = "Optional offline notification (OFF by default)",
                        checked = preferences.dailyReminderEnabled,
                        onCheckedChange = { enable ->
                            if (enable) {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                    !DailyReminderScheduler.hasNotificationPermission(context)
                                ) {
                                    notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    permissionDeniedMessage = null
                                    onDailyReminderEnabledChange(true)
                                    DailyReminderScheduler.schedule(
                                        context,
                                        preferences.reminderHour,
                                        preferences.reminderMinute
                                    )
                                }
                            } else {
                                permissionDeniedMessage = null
                                onDailyReminderEnabledChange(false)
                                DailyReminderScheduler.cancel(context)
                            }
                        }
                    )

                    val permissionRevoked = preferences.dailyReminderEnabled &&
                        !DailyReminderScheduler.hasNotificationPermission(context)
                    val warningText = permissionDeniedMessage ?: if (permissionRevoked) {
                        "Notification permission was turned off in system settings. Re-enable notifications for Masnoon Duas to receive daily reminders."
                    } else null

                    if (warningText != null) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MasnoonTheme.colors.goldTint,
                            border = BorderStroke(1.dp, MasnoonTheme.colors.gold.copy(alpha = 0.45f))
                        ) {
                            Text(
                                text = warningText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                            )
                        }
                    }

                    if (preferences.dailyReminderEnabled) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 8.dp),
                            color = MasnoonTheme.colors.border
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    TimePickerDialog(
                                        context,
                                        { _, hourOfDay, minute ->
                                            onReminderTimeChange(hourOfDay, minute)
                                            DailyReminderScheduler.schedule(context, hourOfDay, minute)
                                        },
                                        preferences.reminderHour,
                                        preferences.reminderMinute,
                                        false
                                    ).show()
                                }
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Reminder time",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Tap to change time",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MasnoonTheme.colors.textSecondary
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MasnoonTheme.colors.goldTint
                            ) {
                                Text(
                                    text = DailyReminderScheduler.formatTime(
                                        preferences.reminderHour,
                                        preferences.reminderMinute
                                    ),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MasnoonTheme.colors.gold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            // About row
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onAboutClick),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MasnoonTheme.colors.border)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "About & Sources",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Offline privacy note, hadith sources & scholar notice",
                                style = MaterialTheme.typography.bodySmall,
                                color = MasnoonTheme.colors.textSecondary
                            )
                        }
                        Icon(
                            imageVector = AppIcons.ChevronRight,
                            contentDescription = null,
                            tint = MasnoonTheme.colors.textSecondary,
                            modifier = Modifier.size(20.dp)
                        )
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
private fun SettingsCard(
    title: String,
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
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = MasnoonTheme.colors.textSecondary
            )
            content()
        }
    }
}

@Composable
private fun ToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MasnoonTheme.colors.textSecondary
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                checkedTrackColor = MaterialTheme.colorScheme.primary
            )
        )
    }
}
