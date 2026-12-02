package com.example.english_study_course.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.english_study_course.auth.AuthRepository
import com.example.english_study_course.model.UserProfile
import com.example.english_study_course.ui.theme.ThemeMode
import com.example.english_study_course.ui.theme.ThemeState

@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    var remindersOn by rememberSaveable { mutableStateOf(true) }
    val context = LocalContext.current

    var profile by remember { mutableStateOf<UserProfile?>(null) }
    //Получение данных профиля из FireStore
    LaunchedEffect(Unit) {
        AuthRepository.getProfile().onSuccess { profile = it }
    }

    AppScreenScaffold(title = "Профиль") { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        profile?.let {
                            Text(
                                text = it.name.take(1).uppercase(),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }

                    }
                }

                Column {
                    profile?.let {
                        Text(it.name, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = it.level,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Напоминания", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = "Ежедневно в 19:00",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                // TODO: включать / отключать уведомления
                Switch(checked = remindersOn, onCheckedChange = { remindersOn = it })
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Тема оформления", style = MaterialTheme.typography.bodyLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThemeMode.entries.forEach { mode ->
                        FilterChip(
                            selected = ThemeState.mode == mode,
                            onClick = { ThemeState.set(context, mode) },
                            label = { Text(mode.label) }
                        )
                    }
                }
            }

            OutlinedButton(
                onClick = { /* TODO: загрузка уроков для офлайн-режима */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Загрузить уроки для офлайн")
            }

            Spacer(Modifier.weight(1f))

            TextButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Выйти")
            }
        }
    }
}
