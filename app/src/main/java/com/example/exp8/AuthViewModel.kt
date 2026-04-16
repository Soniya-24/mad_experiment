package com.example.exp8

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class AuthViewModel : ViewModel() {
    private val auth: FirebaseAuth by lazy { Firebase.auth }

    var currentUser = mutableStateOf(auth.currentUser)
        private set

    init {
        auth.addAuthStateListener {
            currentUser.value = it.currentUser
        }
    }

    fun signUp(email: String, password: String, onResult: (Result<Unit>) -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            onResult(Result.failure(IllegalArgumentException("Email and password cannot be empty")))
            return
        }
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(Result.success(Unit))
                } else {
                    onResult(Result.failure(task.exception ?: Exception("Signup failed")))
                }
            }
    }

    fun signIn(email: String, password: String, onResult: (Result<Unit>) -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            onResult(Result.failure(IllegalArgumentException("Email and password cannot be empty")))
            return
        }
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(Result.success(Unit))
                } else {
                    onResult(Result.failure(task.exception ?: Exception("Login failed")))
                }
            }
    }

    fun signOut() {
        auth.signOut()
    }
}
