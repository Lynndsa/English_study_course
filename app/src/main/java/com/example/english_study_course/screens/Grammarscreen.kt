package com.example.english_study_course.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.english_study_course.model.CourseData

@Composable
fun GrammarScreen(
    levelId: Int,
    onExit: () -> Unit,
    onNext: () -> Unit
) {
    val level = CourseData.levelById(levelId) ?: return
    val grammar = level.grammar

    var selected by rememberSaveable { mutableStateOf<Int?>(null) }
    var checked by rememberSaveable { mutableStateOf(false) }

    LessonScaffold(
        title = "Уровень ${level.id}. ${level.title}",
        stepLabel = "Шаг 2 из 3 · Грамматика",
        progress = 1f / 3f,
        onExit = onExit
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(grammar.title, style = MaterialTheme.typography.headlineSmall)
            Text(grammar.rule, style = MaterialTheme.typography.bodyLarge)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    grammar.examples.forEach { Text(it) }
                }
            }

            Text("Упражнение", style = MaterialTheme.typography.titleMedium)
            Text(grammar.question, style = MaterialTheme.typography.bodyLarge)

            grammar.options.forEachIndexed { i, option ->
                OptionItem(
                    text = option,
                    state = optionState(i, selected, checked, grammar.correctIndex),
                    enabled = !checked
                ) { selected = i }
            }
        }

        Button(
            onClick = { if (!checked) checked = true else onNext() },
            enabled = selected != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (!checked) "Проверить" else "Далее")
        }
    }
}