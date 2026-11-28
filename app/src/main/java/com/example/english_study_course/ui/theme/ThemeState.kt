package com.example.english_study_course.ui.theme

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.edit

enum class ThemeMode(val label: String) {
    SYSTEM("Системная"),
    LIGHT("Светлая"),
    DARK("Тёмная")
}

/** Выбранная тема. Сохраняется в SharedPreferences и переживает перезапуск приложения. */
object ThemeState {
    private const val PREFS = "settings"
    private const val KEY_THEME = "theme_mode"

    var mode by mutableStateOf(ThemeMode.SYSTEM)
        private set

    /** Вызывается один раз в MainActivity до setContent. */
    fun init(context: Context) {
        val saved = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_THEME, null)
        mode = ThemeMode.entries.firstOrNull { it.name == saved } ?: ThemeMode.SYSTEM
    }

    fun set(context: Context, newMode: ThemeMode) {
        mode = newMode
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit {
                putString(KEY_THEME, newMode.name)
            }
    }
}