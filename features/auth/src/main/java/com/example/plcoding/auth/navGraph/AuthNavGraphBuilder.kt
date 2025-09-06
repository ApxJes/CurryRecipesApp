package com.example.plcoding.auth.navGraph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.plcoding.auth.components.SignInScreen
import com.example.plcoding.auth.components.SignUpScreen
import com.example.plcoding.auth.components.SplashScreen

fun NavGraphBuilder.authNavGraph(navController: NavHostController) {
    composable(AuthNavRoute.SPLASH_ROUTE) {
        SplashScreen(navController)
    }
    composable(AuthNavRoute.LOGIN_ROUTE) {
        SignInScreen(navController)
    }
    composable(AuthNavRoute.SIGNUP_ROUTE) {
        SignUpScreen(navController)
    }
}
