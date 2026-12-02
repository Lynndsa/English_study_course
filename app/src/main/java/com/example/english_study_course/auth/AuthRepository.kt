package com.example.english_study_course.auth

import com.example.english_study_course.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.userProfileChangeRequest
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

object AuthRepository {

    private val auth get() = FirebaseAuth.getInstance()
    private val db get() = FirebaseFirestore.getInstance()

    val isLoggedIn: Boolean get() = auth.currentUser != null

    suspend fun register(profile: UserProfile): Result<Unit> {
        var user: FirebaseUser? = null
        return try {
            user = profile.password?.let { auth.createUserWithEmailAndPassword(profile.email, it) }
                ?.await()?.user
                ?: error("Пользователь не создан")

            db.collection("users").document(user.uid).set(
                mapOf(
                    "name" to profile.name,
                    "email" to profile.email,
                    "level" to profile.level,
                    "createdAt" to FieldValue.serverTimestamp()
                )
            ).await()

            Result.success(Unit)
        } catch (e: Exception) {
            // ручной откат: если аккаунт успел создаться, удаляем его
            withContext(NonCancellable) {
                runCatching { user?.delete()?.await() }
            }
            if (e is CancellationException) throw e
            Result.failure(e)
        }
    }

    suspend fun login(email: String, password: String): Result<Unit> = runCatching {
        auth.signInWithEmailAndPassword(email, password).await()
    }
    suspend fun getProfile(): Result<UserProfile> = runCatching {
        val user = auth.currentUser ?: error("Пользователь не авторизован")
        val doc = db.collection("users").document(user.uid).get().await()

        UserProfile(
            name = doc.getString("name") ?: user.displayName.orEmpty(),
            email = doc.getString("email") ?: user.email.orEmpty(),
            level = doc.getString("level") ?: "A1",
            password = null
        )
    }

    fun logout() = auth.signOut()

    /** Человекочитаемое сообщение об ошибке */
    fun errorMessage(e: Throwable): String = when (e) {
        is FirebaseAuthUserCollisionException -> "Этот email уже зарегистрирован"
        is FirebaseAuthWeakPasswordException -> "Слишком простой пароль"
        is FirebaseAuthInvalidUserException,
        is FirebaseAuthInvalidCredentialsException -> "Неверная почта или пароль"
        is FirebaseNetworkException -> "Нет подключения к интернету"
        else -> "Ошибка: ${e.localizedMessage ?: "попробуйте позже"}"
    }
}