package com.example.english_study_course.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.english_study_course.model.CourseData
import com.example.english_study_course.model.DemoProgress

@Composable
fun ResultScreen(
    levelId: Int,
    correct: Int,
    total: Int,
    onNextLevel: () -> Unit,
    onRetry: () -> Unit,
    onToLevels: () -> Unit
) {
    val percent = if (total == 0) 0 else correct * 100 / total
    val passed = percent >= DemoProgress.PASS_PERCENT
    val hasNext = CourseData.levelById(levelId + 1) != null

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("$correct / $total", style = MaterialTheme.typography.displayLarge)
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (passed) "Уровень пройден!" else "Пока не получилось",
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (passed) {
                    "Результат: $percent%"
                } else {
                    "Чтобы открыть следующий уровень, нужно набрать не менее " +
                            "${DemoProgress.PASS_PERCENT}%. Ваш результат: $percent%"
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            if (percent < 100) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Слова с ошибками добавлены во вкладку «Повторение»",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(32.dp))

            if (passed && hasNext) {
                Button(onClick = onNextLevel, modifier = Modifier.fillMaxWidth()) {
                    Text("Следующий уровень")
                }
            }
            if (!passed) {
                Button(onClick = onRetry, modifier = Modifier.fillMaxWidth()) {
                    Text("Пройти заново")
                }
            }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onToLevels, modifier = Modifier.fillMaxWidth()) {
                Text("К списку уровней")
            }
        }
    }
}