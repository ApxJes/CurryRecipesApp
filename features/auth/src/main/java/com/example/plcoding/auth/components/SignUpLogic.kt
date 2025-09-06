package com.example.plcoding.auth.components

import androidx.compose.material3.SnackbarHostState
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

fun signUp(
    email: String,
    password: String,
    confirmPassword: String,
    scaffoldState: SnackbarHostState,
    scope: CoroutineScope,
    onSuccess: () -> Unit
) {
    when {
        email.isEmpty() -> scope.launch { scaffoldState.showSnackbar("Email can't be empty") }
        password.isEmpty() -> scope.launch { scaffoldState.showSnackbar("Password can't be empty") }
        confirmPassword.isEmpty() -> scope.launch { scaffoldState.showSnackbar("Confirm Password can't be empty") }
        confirmPassword != password -> scope.launch { scaffoldState.showSnackbar("Passwords do not match") }
        else -> {
            Firebase.auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener { authResult ->
                    authResult.user?.sendEmailVerification()
                        ?.addOnSuccessListener {
                            scope.launch { scaffoldState.showSnackbar("Verification email sent. Check your inbox.") }
                            onSuccess()
                        }
                        ?.addOnFailureListener {
                            scope.launch { scaffoldState.showSnackbar(it.message ?: "Failed to send verification email") }
                        }
                }
                .addOnFailureListener { e ->
                    scope.launch { scaffoldState.showSnackbar(e.message ?: "Sign up failed") }
                }
        }
    }
}
