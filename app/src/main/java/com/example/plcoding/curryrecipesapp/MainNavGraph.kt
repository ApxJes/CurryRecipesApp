package com.example.plcoding.curryrecipesapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.plcoding.auth.navGraph.AuthNavRoute
import com.example.plcoding.auth.navGraph.authNavGraph

@Composable
fun MainNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AuthNavRoute.SPLASH_ROUTE
    ) {
        authNavGraph(navController = navController)
    }
}

