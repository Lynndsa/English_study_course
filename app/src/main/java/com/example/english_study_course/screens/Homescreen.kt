package com.example.english_study_course.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import com.example.english_study_course.model.CourseData
import com.example.english_study_course.model.DemoProgress
import com.example.english_study_course.model.Stage

@Composable
fun HomeScreen(onStageClick: (stageId: Int) -> Unit) {
    val totalLevels = CourseData.allLevels.size
    val doneLevels = CourseData.allLevels.count { DemoProgress.isCompleted(it.id) }

    AppScreenScaffold(title = "Курс английского") { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "Прогресс курса: ${(doneLevels * 100) / totalLevels}%",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { doneLevels / totalLevels.toFloat() },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            items(CourseData.stages) { stage ->
                StageCard(stage = stage, onClick = onStageClick)
            }
        }
    }
}

@Composable
private fun StageCard(stage: Stage, onClick: (Int) -> Unit) {
    val unlocked = DemoProgress.isLevelUnlocked(stage.levels.first().id)
    val done = stage.levels.count { DemoProgress.isCompleted(it.id) }
    val finished = done == stage.levels.size

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (unlocked) 1f else 0.5f)
            .clickable(enabled = unlocked) { onClick(stage.id) }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = when {
                    !unlocked -> Icons.Default.Lock
                    finished -> Icons.Default.CheckCircle
                    else -> Icons.Default.PlayArrow
                },
                contentDescription = null
            )
            Column {
                Text(
                    text = "Этап ${stage.id}. ${stage.title}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = if (unlocked) "Пройдено уровней: $done из ${stage.levels.size}" else "Закрыт",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
