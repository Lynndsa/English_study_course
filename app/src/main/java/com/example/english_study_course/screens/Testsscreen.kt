package com.example.english_study_course.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.english_study_course.model.CourseData
import com.example.english_study_course.model.DemoProgress
import com.example.english_study_course.model.Level
import com.example.english_study_course.model.Word
import kotlin.random.Random

private class Question(
    val word: Word,
    val options: List<String>,
    val correctIndex: Int
)

/** Для каждого слова уровня: правильный перевод + 3 случайных неверных (порядок фиксирован по слову). */
private fun buildQuestions(level: Level): List<Question> {
    val allTranslations = CourseData.allLevels.flatMap { it.words }.map { it.ru }
    return level.words.map { word ->
        val random = Random(word.en.hashCode())
        val wrong = allTranslations.filter { it != word.ru }.shuffled(random).take(3)
        val options = (wrong + word.ru).shuffled(random)
        Question(word, options, options.indexOf(word.ru))
    }
}

@Composable
fun TestScreen(
    levelId: Int,
    onExit: () -> Unit,
    onFinished: (correct: Int, total: Int) -> Unit
) {
    val level = CourseData.levelById(levelId) ?: return
    val questions = remember(levelId) { buildQuestions(level) }

    var index by rememberSaveable { mutableIntStateOf(0) }
    var selected by rememberSaveable { mutableStateOf<Int?>(null) }
    var checked by rememberSaveable { mutableStateOf(false) }
    var correctCount by rememberSaveable { mutableIntStateOf(0) }

    val question = questions[index]
    val isLast = index == questions.size - 1

    LessonScaffold(
        title = "Уровень ${level.id}. ${level.title}",
        stepLabel = "Шаг 3 из 3 · Тест · вопрос ${index + 1}/${questions.size}",
        progress = 2f / 3f + index / questions.size.toFloat() / 3f,
        onExit = onExit
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Выберите перевод слова «${question.word.en}»",
                style = MaterialTheme.typography.titleLarge
            )
            question.options.forEachIndexed { i, option ->
                OptionItem(
                    text = option,
                    state = optionState(i, selected, checked, question.correctIndex),
                    enabled = !checked
                ) { selected = i }
            }
        }

        Button(
            onClick = {
                val choice = selected
                when {
                    !checked -> {
                        checked = true
                        if (choice == question.correctIndex) {
                            correctCount++
                        } else {
                            DemoProgress.addToReview(question.word)
                        }
                    }
                    !isLast -> {
                        index++
                        selected = null
                        checked = false
                    }
                    else -> {
                        DemoProgress.saveScore(levelId, correctCount * 100 / questions.size)
                        onFinished(correctCount, questions.size)
                    }
                }
            },
            enabled = selected != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                when {
                    !checked -> "Проверить"
                    !isLast -> "Далее"
                    else -> "Завершить"
                }
            )
        }
    }
}