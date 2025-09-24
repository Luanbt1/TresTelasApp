package com.example.app.uii

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.exemplo.app.data.PreferencesRepository

@Composable
fun LoginScreen(
    onSubmit: (String) -> Unit,
    saveName: (String) -> Unit,
    repo: PreferencesRepository,
    goSettings: () -> Unit,
) {
    val savedName by repo.name.collectAsState(initial = "")
    var name by remember(savedName) { mutableStateOf(savedName) }

    Scaffold(
        topBar = {
            SmallTopAppBar() { Text("Login") }
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Seu nome") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { if (name.isNotBlank()) onSubmit(name) })
            )
            Spacer(Modifier.height(16.dp))
            Button(
                enabled = name.isNotBlank(),
                onClick = {
                    saveName(name)
                    onSubmit(name)
                }
            ) { Text("Entrar") }
        }
    }
}

@Composable
fun SmallTopAppBar(navigationIcon: @Composable () -> Unit) {
    TODO("Not yet implemented")
}
