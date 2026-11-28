package com.example.english_study_course.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp

/** Общий каркас для стандартных экранов: заголовок, опциональная кнопка «Назад» и дополнительные действия. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreenScaffold(
    title: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Назад"
                            )
                        }
                    }
                },
                actions = actions
            )
        },
        content = content
    )
}

/** Каркас экранов урока: заголовок, крестик выхода, подпись шага и полоса прогресса. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonScaffold(
    title: String,
    stepLabel: String,
    progress: Float,
    onExit: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.Default.Close, contentDescription = "Выйти из урока")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stepLabel,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth()
            )
            content()
        }
    }
}

enum class OptionState { Idle, Selected, Correct, Wrong }

/** Определяет, как выглядит вариант ответа до и после проверки. */
fun optionState(index: Int, selected: Int?, checked: Boolean, correct: Int): OptionState =
    if (!checked) {
        if (selected == index) OptionState.Selected else OptionState.Idle
    } else {
        when {
            index == correct -> OptionState.Correct
            index == selected -> OptionState.Wrong
            else -> OptionState.Idle
        }
    }

/** Вариант ответа (используется в грамматике и тесте). */
@Composable
fun OptionItem(
    text: String,
    state: OptionState,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(12.dp)
    // тёмная ли сейчас тема приложения (учитывает ручной выбор, а не только системную)
    val isDark = colors.background.luminance() < 0.5f

    val border: Color
    val container: Color
    val content: Color
    when (state) {
        OptionState.Idle -> { border = colors.outline; container = Color.Transparent; content = colors.onSurface }
        OptionState.Selected -> { border = colors.primary; container = colors.primaryContainer; content = colors.onPrimaryContainer }
        OptionState.Correct -> {
            if (isDark) {
                border = Color(0xFF81C784); container = Color(0xFF1B5E20); content = Color(0xFFC8E6C9)
            } else {
                border = Color(0xFF2E7D32); container = Color(0xFFC8E6C9); content = Color(0xFF1B5E20)
            }
        }
        OptionState.Wrong -> { border = colors.error; container = colors.errorContainer; content = colors.onErrorContainer }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(container)
            .border(1.dp, border, shape)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(14.dp)
    ) {
        Text(text = text, style = MaterialTheme.typography.bodyLarge, color = content)
    }
}