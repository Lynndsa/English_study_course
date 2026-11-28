package com.example.english_study_course.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.english_study_course.model.CourseData
import com.example.english_study_course.model.DemoProgress

@Composable
fun CardsScreen(
    levelId: Int,
    onExit: () -> Unit,
    onFinished: () -> Unit
) {
    val level = CourseData.levelById(levelId) ?: return
    val count = level.words.size

    var index by rememberSaveable { mutableIntStateOf(0) }
    var revealed by rememberSaveable { mutableStateOf(false) }
    val word = level.words[index]

    fun next() {
        if (index < count - 1) {
            index++
            revealed = false
        } else {
            onFinished()
        }
    }

    LessonScaffold(
        title = "Уровень ${level.id}. ${level.title}",
        stepLabel = "Шаг 1 из 3 · Слова · ${index + 1}/$count",
        progress = index / count.toFloat() / 3f,
        onExit = onExit
    ) {
        Card(modifier = Modifier.fillMaxWidth().weight(1f)) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(word.en, style = MaterialTheme.typography.displayMedium)
                Text(
                    text = word.transcription,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(24.dp))
                if (revealed) {
                    Text(word.ru, style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = word.example,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        if (!revealed) {
            Button(
                onClick = { revealed = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Показать перевод")
            }
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = {
                        DemoProgress.addToReview(word)
                        next()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Повторить")
                }
                Button(
                    onClick = { next() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Знаю")
                }
            }
        }
    }
}