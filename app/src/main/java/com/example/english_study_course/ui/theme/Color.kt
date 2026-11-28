package com.example.english_study_course.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance

// ===== Светлая тема =====
private val LightPrimary = Color(0xFF4355B9)     // кнопки, акценты, выбранные элементы
private val LightBackground = Color(0xFFFAFAFC)  // фон экранов
private val LightCard = Color(0xFFEEF0F6)        // карточки и поля
private val LightText = Color(0xFF1B1B1F)        // основной текст
private val LightError = Color(0xFFBA1A1A)       // ошибки

// ===== Тёмная тема =====
private val DarkPrimary = Color(0xFFAAB4FF)
private val DarkBackground = Color(0xFF121316)
private val DarkCard = Color(0xFF1F2025)
private val DarkText = Color(0xFFE4E1E6)
private val DarkError = Color(0xFFFFB4AB)

val LightColors = buildScheme(LightPrimary, LightBackground, LightCard, LightText, LightError)
val DarkColors = buildScheme(DarkPrimary, DarkBackground, DarkCard, DarkText, DarkError)

/**
 * Собирает полную схему Material 3 из пяти основных цветов.
 * Остальные оттенки (контейнеры, границы, второстепенный текст) получаются смешиванием,
 * поэтому в приложении не остаётся стандартных фиолетовых цветов.
 * lightColorScheme используется для обеих тем: мы всё равно задаём каждый цвет сами.
 */
private fun buildScheme(
    primary: Color,
    background: Color,
    card: Color,
    text: Color,
    error: Color
): ColorScheme {
    // текст на акцентном цвете: чёрный или белый, смотря что контрастнее
    val onPrimary = if (primary.luminance() > 0.18f) Color.Black else Color.White
    val onError = if (error.luminance() > 0.18f) Color.Black else Color.White
    val primaryContainer = lerp(background, primary, 0.25f)
    val errorContainer = lerp(background, error, 0.25f)
    val secondaryText = lerp(text, background, 0.35f)

    return lightColorScheme(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = text,
        secondary = primary,
        onSecondary = onPrimary,
        secondaryContainer = primaryContainer,
        onSecondaryContainer = text,
        tertiary = primary,
        onTertiary = onPrimary,
        tertiaryContainer = primaryContainer,
        onTertiaryContainer = text,
        error = error,
        onError = onError,
        errorContainer = errorContainer,
        onErrorContainer = text,
        background = background,
        onBackground = text,
        surface = background,
        onSurface = text,
        surfaceVariant = card,
        onSurfaceVariant = secondaryText,
        outline = lerp(text, background, 0.55f),
        outlineVariant = lerp(text, background, 0.8f),
        inverseSurface = text,
        inverseOnSurface = background,
        inversePrimary = primary,
        surfaceDim = background,
        surfaceBright = background,
        surfaceContainerLowest = background,
        surfaceContainerLow = card,
        surfaceContainer = background,   // нижнее меню и верхняя панель сливаются с фоном
        surfaceContainerHigh = card,
        surfaceContainerHighest = card   // карточки
    )
}