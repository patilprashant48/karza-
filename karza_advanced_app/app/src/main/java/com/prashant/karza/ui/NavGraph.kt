package com.prashant.karza.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.prashant.karza.ui.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("gallery") { GalleryScreen(navController) }
        composable("camera") { CameraScreen(navController) }
        composable("profile") { ProfileScreen(navController) }
    }
}
