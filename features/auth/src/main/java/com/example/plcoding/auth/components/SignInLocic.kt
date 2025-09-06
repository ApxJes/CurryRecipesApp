package com.example.plcoding.auth.components

import androidx.compose.material3.SnackbarHostState
import androidx.navigation.NavController
import com.example.plcoding.auth.navGraph.AuthNavRoute
import com.example.plcoding.share.NavRoute
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

fun signIn(
    email: String,
    password: String,
    scaffoldState: SnackbarHostState,
    scope: CoroutineScope,
    navController: NavController
) {

    when {
        email.isEmpty() -> scope.launch {
            scaffoldState.showSnackbar(message = "Email can't be empty")
        }

        password.isEmpty() -> {
            scope.launch { scaffoldState.showSnackbar("Password can't be empty") }
        }

        else -> {
            Firebase.auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener { authResult ->
                    val user = authResult.user
                    if(user != null && user.isEmailVerified) {
                        navController.navigate(NavRoute.HOME_ROUTE) {
                            popUpTo(AuthNavRoute.LOGIN_ROUTE) { inclusive = true}
                        }
                    }
                }
                .addOnFailureListener { e ->
                    scope.launch { scaffoldState.showSnackbar(e.message ?: "Login failed") }
                }
        }
    }
}