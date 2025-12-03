package com.example.mastermind


import android.annotation.SuppressLint
import android.widget.Switch
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.compose.material3.Switch
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Settings(navController: NavHostController) {
    val context = LocalContext.current

    // Remember settings
    var numColors by remember { mutableStateOf(SettingsManager.getNumColors(context)) }
    var numAttempts by remember { mutableStateOf(SettingsManager.getNumAttempts(context)) }
    var allowDuplicates by remember { mutableStateOf(SettingsManager.getAllowDuplicates(context)) }
    var allowSounds by remember { mutableStateOf(SettingsManager.getAllowSounds(context)) }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    Button(onClick = { navController.navigateUp() }) {
                        Text("Back")
                    }
                },
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Settings")
                    }
                }
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                NumberRow(
                    text = "Number of Colors",
                    value = numColors,
                    onValueChange = { new ->
                        numColors = new
                        SettingsManager.setNumColors(context, new)
                    }
                )

                NumberRow(
                    text = "Number of Attempts",
                    value = numAttempts,
                    onValueChange = { new ->
                        numAttempts = new
                        SettingsManager.setNumAttempts(context, new)
                    }
                )

                LabeledSwitch(
                    text = "Allow Duplicates",
                    isChecked = allowDuplicates,
                    onCheckedChange = { value ->
                        allowDuplicates = value
                        SettingsManager.setAllowDuplicates(context, value)
                    }
                )

                LabeledSwitch(
                    text = "Allow Sounds",
                    isChecked = allowSounds,
                    onCheckedChange = { value ->
                        allowSounds = value
                        SettingsManager.setAllowSounds(context, value)
                    }
                )
            }
        }
    )
}



@Composable
fun LabeledSwitch(
    text: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text)

        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
fun NumberRow(
    text: String,
    value: Int,
    onValueChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { if (value > 1) onValueChange(value - 1) }) {
                Text("-")
            }

            Text(
                text = value.toString(),
                modifier = Modifier.padding(horizontal = 16.dp),
                fontSize = 20.sp
            )

            Button(onClick = { if (value < 10) onValueChange(value + 1) }) {
                Text("+")
            }
        }
    }
}