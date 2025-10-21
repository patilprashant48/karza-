package com.prashant.karza.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavHostController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Karza Home") }) }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Button(onClick = { navController.navigate("gallery") }, modifier = Modifier.fillMaxWidth()) {
                Text("Open Gallery")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { navController.navigate("camera") }, modifier = Modifier.fillMaxWidth()) {
                Text("Open Camera")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { navController.navigate("profile") }, modifier = Modifier.fillMaxWidth()) {
                Text("Profile")
            }
        }
    }
}
