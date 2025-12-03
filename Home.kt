package com.example.mastermind

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.navigation.NavHostController

@Composable
fun Home(navController: NavHostController) {
    Text(modifier = Modifier.fillMaxSize(),
        text = "MasterMind")
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        Text("MasterMind")
        Button(onClick = {
            navController.navigate("Play")
        }) {
            Text(text = "Go to Play")
        }
        Button(onClick = {
            navController.navigate("Settings")
        }) {
            Text(text = "Go to settings")
        }
        Button(onClick = {
            navController.navigate("HowTo")
        }) {
            Text(text = "HowTo")
        }


    }
}