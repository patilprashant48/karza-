package com.prashant.karza.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun ProfileScreen(navController: NavHostController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Profile") }) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp)) {
            Text("Demo user: karza_user")
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { navController.navigate("login") }, modifier = Modifier.fillMaxWidth()) {
                Text("Logout")
            }
        }
    }
}
