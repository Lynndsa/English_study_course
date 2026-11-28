package com.example.english_study_course

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.english_study_course.navigation.AppNavHost
import com.example.english_study_course.ui.theme.Englishstudy_courseTheme
import com.example.english_study_course.ui.theme.ThemeState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ThemeState.init(applicationContext)
        setContent {
            Englishstudy_courseTheme {
                AppNavHost()
            }
        }
    }
}