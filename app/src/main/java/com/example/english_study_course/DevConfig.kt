package com.example.english_study_course

/**
 Флаги для разработки: позволяют быстро пройти дальше входа/регистрации и посмотреть все экраны
 */
object DevConfig {
    /** true: кнопки "Войти" и "Создать аккаунт" пропускают даже при пустых или неверных полях */
    const val SKIP_AUTH_VALIDATION = false

    /** true: все этапы и уровни открыты, не нужно проходить тесты на 70% */
    const val UNLOCK_ALL_LEVELS = false
}