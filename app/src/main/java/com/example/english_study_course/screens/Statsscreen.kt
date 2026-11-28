package com.example.english_study_course.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.coerceAtLeast
import androidx.compose.ui.unit.dp
import com.example.english_study_course.model.CourseData
import com.example.english_study_course.model.DemoProgress

@Composable
fun StatsScreen() {
    val levels = CourseData.allLevels
    val completed = levels.filter { DemoProgress.isCompleted(it.id) }
    val learnedWords = completed.sumOf { it.words.size }
    val scores = DemoProgress.scores.values
    val average = if (scores.isEmpty()) "—" else "${scores.sum() / scores.size}%"

    AppScreenScaffold(title = "Статистика") { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Слов изучено", learnedWords.toString(), Modifier.weight(1f))
                StatCard("Уровней пройдено", "${completed.size} из ${levels.size}", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Средний результат", average, Modifier.weight(1f))
                StatCard("На повторении", "${DemoProgress.review.size}", Modifier.weight(1f))
            }

            Text("Результаты по уровням", style = MaterialTheme.typography.titleMedium)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                levels.forEach { level ->
                    val percent = DemoProgress.scores[level.id]
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = percent?.let { "$it%" } ?: "—",
                            style = MaterialTheme.typography.labelSmall
                        )
                        Box(
                            modifier = Modifier
                                .width(28.dp)
                                .height(((percent ?: 0) * 0.9f).dp.coerceAtLeast(4.dp))
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    MaterialTheme.colorScheme.primary.copy(
                                        alpha = if (percent == null) 0.2f else 1f
                                    )
                                )
                        )
                        Text("${level.id}", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(value, style = MaterialTheme.typography.headlineMedium)
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
