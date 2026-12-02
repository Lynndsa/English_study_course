package com.example.english_study_course.model

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import com.example.english_study_course.DevConfig
data class UserProfile(
    val name: String,
    val email: String,
    val password: String?,
    val level: String
)
data class Word(
    val en: String,
    val transcription: String,
    val ru: String,
    val example: String
)

data class Grammar(
    val title: String,
    val rule: String,
    val examples: List<String>,
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

data class Level(
    val id: Int,
    val title: String,
    val words: List<Word>,
    val grammar: Grammar
)

data class Stage(
    val id: Int,
    val title: String,
    val levels: List<Level>
)

/** Тестовые данные курса. Позже на Room */
object CourseData {

    private fun w(en: String, tr: String, ru: String, example: String) = Word(en, tr, ru, example)

    val stages: List<Stage> = listOf(
        Stage(
            id = 1, title = "Знакомство",
            levels = listOf(
                Level(
                    id = 1, title = "Приветствия",
                    words = listOf(
                        w("hello", "[həˈləʊ]", "привет", "Hello, my name is Anna."),
                        w("goodbye", "[ˌɡʊdˈbaɪ]", "до свидания", "Goodbye, see you tomorrow."),
                        w("please", "[pliːz]", "пожалуйста", "Please, sit down."),
                        w("thanks", "[θæŋks]", "спасибо", "Thanks for your help."),
                        w("sorry", "[ˈsɒri]", "извините", "Sorry, I am late.")
                    ),
                    grammar = Grammar(
                        title = "Глагол to be",
                        rule = "I am, you are, he / she / it is, we / they are.",
                        examples = listOf("I am a student.", "She is from Russia."),
                        question = "She ___ a teacher.",
                        options = listOf("am", "is", "are"),
                        correctIndex = 1
                    )
                ),
                Level(
                    id = 2, title = "Семья",
                    words = listOf(
                        w("mother", "[ˈmʌðə]", "мама", "My mother is a doctor."),
                        w("father", "[ˈfɑːðə]", "папа", "My father works a lot."),
                        w("brother", "[ˈbrʌðə]", "брат", "I have one brother."),
                        w("sister", "[ˈsɪstə]", "сестра", "Her sister is ten."),
                        w("family", "[ˈfæməli]", "семья", "We have a big family.")
                    ),
                    grammar = Grammar(
                        title = "Притяжательные местоимения",
                        rule = "my — мой, your — твой, his — его, her — её, our — наш, their — их.",
                        examples = listOf("This is my mother.", "His sister is a doctor."),
                        question = "Anna loves ___ brother.",
                        options = listOf("his", "her", "my"),
                        correctIndex = 1
                    )
                )
            )
        ),
        Stage(
            id = 2, title = "Повседневность",
            levels = listOf(
                Level(
                    id = 3, title = "Еда",
                    words = listOf(
                        w("apple", "[ˈæpl]", "яблоко", "I eat an apple every day."),
                        w("bread", "[bred]", "хлеб", "We buy bread in the morning."),
                        w("cheese", "[tʃiːz]", "сыр", "She likes cheese."),
                        w("water", "[ˈwɔːtə]", "вода", "Can I have some water?"),
                        w("milk", "[mɪlk]", "молоко", "He drinks milk for breakfast.")
                    ),
                    grammar = Grammar(
                        title = "Артикли a / an",
                        rule = "Перед согласным звуком ставим a, перед гласным — an.",
                        examples = listOf("a banana", "an apple"),
                        question = "I have ___ apple.",
                        options = listOf("a", "an"),
                        correctIndex = 1
                    )
                ),
                Level(
                    id = 4, title = "Дом",
                    words = listOf(
                        w("house", "[haʊs]", "дом", "Their house is near the park."),
                        w("kitchen", "[ˈkɪtʃɪn]", "кухня", "Mom is in the kitchen."),
                        w("room", "[ruːm]", "комната", "My room is small."),
                        w("window", "[ˈwɪndəʊ]", "окно", "Open the window, please."),
                        w("door", "[dɔː]", "дверь", "Close the door.")
                    ),
                    grammar = Grammar(
                        title = "There is / There are",
                        rule = "There is — для единственного числа, there are — для множественного.",
                        examples = listOf("There is a table in the room.", "There are two windows."),
                        question = "There ___ three chairs in the kitchen.",
                        options = listOf("is", "are"),
                        correctIndex = 1
                    )
                )
            )
        ),
        Stage(
            id = 3, title = "Путешествия",
            levels = listOf(
                Level(
                    id = 5, title = "Транспорт",
                    words = listOf(
                        w("bus", "[bʌs]", "автобус", "The bus is late."),
                        w("train", "[treɪn]", "поезд", "The train leaves at six."),
                        w("car", "[kɑː]", "машина", "He has a new car."),
                        w("taxi", "[ˈtæksi]", "такси", "Let's take a taxi."),
                        w("ticket", "[ˈtɪkɪt]", "билет", "I need a ticket to London.")
                    ),
                    grammar = Grammar(
                        title = "Present Simple",
                        rule = "К глаголу после he / she / it добавляем -s: go → goes.",
                        examples = listOf("I go to work by bus.", "She goes to school by train."),
                        question = "He ___ to school by bus.",
                        options = listOf("go", "goes"),
                        correctIndex = 1
                    )
                ),
                Level(
                    id = 6, title = "Город",
                    words = listOf(
                        w("street", "[striːt]", "улица", "The street is very long."),
                        w("shop", "[ʃɒp]", "магазин", "The shop opens at nine."),
                        w("park", "[pɑːk]", "парк", "We walk in the park."),
                        w("school", "[skuːl]", "школа", "My school is near."),
                        w("hospital", "[ˈhɒspɪtl]", "больница", "The hospital is on this street.")
                    ),
                    grammar = Grammar(
                        title = "Предлоги in / on / at",
                        rule = "in — внутри (in a city), on — на поверхности (on the table), at — в точке (at school).",
                        examples = listOf("I live in a small town.", "The book is on the table."),
                        question = "She is ___ school now.",
                        options = listOf("in", "on", "at"),
                        correctIndex = 2
                    )
                )
            )
        )
    )

    val allLevels: List<Level> = stages.flatMap { it.levels }

    fun levelById(id: Int): Level? = allLevels.firstOrNull { it.id == id }

    fun stageById(id: Int): Stage? = stages.firstOrNull { it.id == id }
}

/**
 * Прогресс пользователя в памяти (сбрасывается при закрытии приложения).
 * Позже на Room.
 */
object DemoProgress {
    const val PASS_PERCENT = 70

    /** levelId -> лучший результат в процентах */
    val scores = mutableStateMapOf<Int, Int>()

    /** Слова для повторения */
    val review = mutableStateListOf<Word>()

    fun isCompleted(levelId: Int): Boolean = (scores[levelId] ?: 0) >= PASS_PERCENT

    fun isLevelUnlocked(levelId: Int): Boolean {
        if (DevConfig.UNLOCK_ALL_LEVELS) return true
        val index = CourseData.allLevels.indexOfFirst { it.id == levelId }
        return index == 0 || (index > 0 && isCompleted(CourseData.allLevels[index - 1].id))
    }

    fun saveScore(levelId: Int, percent: Int) {
        if (percent > (scores[levelId] ?: 0)) scores[levelId] = percent
    }

    fun addToReview(word: Word) {
        if (review.none { it.en == word.en }) review.add(word)
    }
}